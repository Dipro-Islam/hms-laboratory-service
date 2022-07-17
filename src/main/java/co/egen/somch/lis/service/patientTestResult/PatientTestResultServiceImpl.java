package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.dto.projection.PatientTestResultEntryProjection;
import co.egen.somch.lis.dto.projection.PatientTestResultProjection;
import co.egen.somch.lis.dto.projection.QPatientTestResultEntryProjection;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.QPatientTestResult;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.service.patientTest.PatientTestService;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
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

    @Override
    public List<PatientTestResultDto> getAllPatientTestResultDetail() {
        List<PatientTestResultDto> patientTestResultRepositoryArrayList = new ArrayList<>();
        return PatientTestResultTransformService.toPatientTestResultDtoList(patientTestResultRepository.findAll(), patientTestResultRepositoryArrayList);
    }

    @Override
    public List<PatientTestResultEntryProjection> getAllPatientTestResultDetail(String patientTestDetailId) {

        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestResult.patientTestDetailId.containsIgnoreCase(patientTestDetailId));
        final JPAQuery<PatientTestResult> patientTestResultJPAQuery = new JPAQuery<>(entityManager);

        patientTestResultJPAQuery.from(qPatientTestResult)
                .leftJoin(qTestItemAttributeGroup).on(qPatientTestResult.testItemAttributeGroupId.eq(qTestItemAttributeGroup.id))
                .where(booleanBuilder);

        return patientTestResultJPAQuery.select(new QPatientTestResultEntryProjection(
                qPatientTestResult.id,
                qTestItemAttributeGroup.attributeGroupName,
                qPatientTestResult.attributeName,
                qPatientTestResult.unit,
                qPatientTestResult.normalRange,
                qPatientTestResult.result,
                qPatientTestResult.showInd
        )).fetch();
    }

    @Override
    public byte[] generateLaboratoryHematologyReport(String patientTestId, String testItemId) throws JRException {
        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/hematology.jrxml");
        if (Objects.isNull(reportFile)) {
            return new byte[0];
        }
        List<PatientTestResultProjection> patientTestResultProjections = patientTestService.getPatientTestForTestResult(patientTestId, testItemId);
        Map<String, Object> params = new HashMap<>();
        params.put("patientTestResultProjections", patientTestResultProjections);

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(patientTestResultProjections)));

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }


}
