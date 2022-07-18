package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.dto.projection.PatientTestResultProjection;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.projection.TestItemProjection;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.service.patientTest.PatientTestService;
import co.egen.somch.lis.service.patientTestDetail.PatientTestDetailService;
import co.egen.somch.lis.service.testItem.TestItemSetupService;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import co.egen.somch.lis.utils.Utils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Service
@AllArgsConstructor
public class PatientTestResultServiceImpl implements PatientTestResultService {
    private final PatientTestResultRepository patientTestResultRepository;
    private final EntityManager entityManager;
    private final PatientTestService patientTestService;
    private final TestItemSetupService testItemSetupService;
    private final PatientTestDetailService patientTestDetailService;

    @Override
    public PatientTestResultDto savePatientTestResult(PatientTestResultDto patientTestResultDto) {
        PatientTestResult testItemAttributeGroup = PatientTestResultTransformService.toPatientTestResult(new PatientTestResult(), patientTestResultDto);
        return PatientTestResultTransformService.toPatientTestResultDto(patientTestResultRepository.save(testItemAttributeGroup), new PatientTestResultDto());
    }

    @Override
    public PatientTestResultDto updatePatientTestResult(PatientTestResultDto testItemAttributeGroupDto) {
        PatientTestResult testItemAttributeGroup = PatientTestResultTransformService.toPatientTestResult(new PatientTestResult(), testItemAttributeGroupDto);
        return PatientTestResultTransformService.toPatientTestResultDto(patientTestResultRepository.save(testItemAttributeGroup), new PatientTestResultDto());
    }

    @Override
    public void deletePatientTestResult(String id) {
        patientTestResultRepository.deleteById(id);
    }

    @Override
    public PatientTestResultDto getPatientTestResult(String id) {
        return PatientTestResultTransformService.toPatientTestResultDto(
                patientTestResultRepository.findById(id).orElseThrow(() -> new NotFoundException("Test Sample", "id", id)),
                new PatientTestResultDto());
    }

    public List<PatientTestResultDto> getAllPatientTestResult() {
        List<PatientTestResultDto> patientTestResultRepositoryArrayList = new ArrayList<>();
        return PatientTestResultTransformService.toPatientTestResultDtoList(patientTestResultRepository.findAll(), patientTestResultRepositoryArrayList);
    }

    @Override
    public byte[] generateLaboratoryHematologyReport(String patientTestId, String testItemId) throws JRException {
        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/pathology_report.jrxml");
        if (Objects.isNull(reportFile)) {
            return new byte[0];
        }
        List<PatientTestResultProjection> patientTestResultProjections = patientTestService.getPatientTestForTestResult(patientTestId, testItemId);
        Map<String, Object> params = new HashMap<>();
        params.put("patientTestResultProjections", patientTestResultProjections);
        PatientTestDto patientTestDto = patientTestService.getById(patientTestId);
        TestItemProjection testItemProjection = testItemSetupService.getTestItemSetup(testItemId);
        PatientTestDetailDto patientTestDetailDto = patientTestDetailService.getByTestItemIdAndPatientTestId(testItemId, patientTestId);

        patientTestDto.setAge(Utils.getAge(patientTestDto.getDob().toLocalDate()));
        patientTestDto.setDepartmentName(testItemProjection.getDepartmentName());
        patientTestDto.setSampleName(testItemProjection.getTestSampleName());
        patientTestDto.setCollectedAt(patientTestDetailDto.getCollectedAt());
        patientTestDto.setReceivedAt(patientTestDetailDto.getReceivedAt());

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(patientTestDto)));

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }


}
