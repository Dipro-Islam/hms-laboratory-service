package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class PatientTestResultServiceImpl implements PatientTestResultService {
    private final PatientTestResultRepository patientTestResultRepository;
    private final EntityManager entityManager;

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
    public List<PatientTestResultDto> getAllPatientTestResultDetail(String patientTestDetailId) {
        List<PatientTestResultDto> patientTestResultRepositoryArrayList = new ArrayList<>();
        return PatientTestResultTransformService.toPatientTestResultDtoList(patientTestResultRepository.findPatientTestResultByPatientTestDetailId(patientTestDetailId), patientTestResultRepositoryArrayList);
    }


}
