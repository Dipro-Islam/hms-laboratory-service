package co.egen.somch.lis.service.patientTestResultLog;

import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.PatientTestResultLog;
import co.egen.somch.lis.repository.PatientTestResultLogRepository;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Slf4j
public class PatientTestResultLogServiceImpl implements PatientTestResultLogService{

    private final PatientTestResultLogRepository patientTestResultLogRepository;
    private final CurrentEmployeeProvider currentEmployeeProvider;

    @Override
    public void saveLog(List<PatientTestResult> patientTestResultList) {
        if (Objects.isNull(patientTestResultList) || patientTestResultList.size() == 0) {
            throw new IllegalArgumentException("patientTestResultList should not be empty!");
        }
        List<PatientTestResultLog> patientTestResultLogList = PatientTestResultTransformService.toPatientTestResultLogList(new ArrayList<>(), patientTestResultList);
        patientTestResultLogRepository.saveAll(
                patientTestResultLogList.parallelStream().map(patientTestResultLog ->
                        patientTestResultLog.setLogCreatedBy(currentEmployeeProvider.getCurrentEmployee().getUserId())).collect(Collectors.toList())
        );
    }
}
