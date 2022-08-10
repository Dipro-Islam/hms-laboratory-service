package co.egen.somch.lis.service.reportEntryService;

import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.lis.dto.ReportEntryDetailDto;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportEntryService {

    private final EntityValidationService entityValidationService;
    private final CurrentEmployeeProvider currentEmployeeProvider;
    private final RegistrationSupport registrationSupport;
    public ReportEntryDetailDto getPatientTest(String id) {
        var testItem = entityValidationService.validatePatientTestDetails(id);
        testItem.setPreparedBy(ObjectUtils.isNotEmpty(testItem.getPreparedBy())?testItem.getPreparedBy():currentEmployeeProvider.getCurrentEmployee().getUserId());
        ReportEntryDetailDto dto= PatientTestDetailTransformService.toReportEntryDetailDto(testItem, new ReportEntryDetailDto());
        dto.setPreparedByName(registrationSupport.getEmployeeName(dto.getPreparedBy()));
        dto.setVerifiedByName(ObjectUtils.isNotEmpty(dto.getVerifiedBy())?registrationSupport.getEmployeeName(dto.getVerifiedBy()):null);
        dto.setFinalizedByName(ObjectUtils.isNotEmpty(dto.getFinalizedBy())?registrationSupport.getEmployeeName(dto.getFinalizedBy()):null);
        dto.setVerifiedByList(registrationSupport.getEmployeeList());
        dto.setFinalizedByList(registrationSupport.getEmployeeList());

        return dto;
    }
}
