package co.egen.somch.lis.service.reportEntryService;

import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.lis.controller.requestDto.ReportEntryDto;
import co.egen.somch.lis.dto.ReportEntryDetailDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportEntryService {

    private final EntityValidationService entityValidationService;
    private final CurrentEmployeeProvider currentEmployeeProvider;
    private final RegistrationSupport registrationSupport;
    private final EntityManager entityManager;
    private final PatientTestDetailRepository patientTestDetailRepository;

    @Transactional
    public ReportEntryDetailDto getPatientTest(String id) {

        JPAQuery<PatientTestDetail> query=new JPAQuery<>(entityManager);
        QPatientTest pt=QPatientTest.patientTest;
        QPatientTestDetail ptd=QPatientTestDetail.patientTestDetail;
        QTestItem ti=QTestItem.testItem;
        QSampleCollection sc=QSampleCollection.sampleCollection;

        var patientTestDetail=query.from(ptd)
                .innerJoin(ptd.patientTest,pt).fetchJoin()
                .innerJoin(ptd.testItem,ti).fetchJoin()
                .innerJoin(ptd.sampleCollection,sc).fetchJoin()
                .where(ptd.id.eq(id))
                .fetchOne();

        ReportEntryDetailDto dto= PatientTestDetailTransformService.toReportEntryDetailDto(patientTestDetail, new ReportEntryDetailDto());
        dto.setPreparedBy(ObjectUtils.isNotEmpty(dto.getPreparedBy())?dto.getPreparedBy():currentEmployeeProvider.getCurrentEmployee().getId());
        dto.setPreparedByName(registrationSupport.getEmployeeName(dto.getPreparedBy()));
        dto.setVerifiedByName(ObjectUtils.isNotEmpty(dto.getVerifiedBy())?registrationSupport.getEmployeeName(dto.getVerifiedBy()):null);
        dto.setFinalizedByName(ObjectUtils.isNotEmpty(dto.getFinalizedBy())?registrationSupport.getEmployeeName(dto.getFinalizedBy()):null);
        dto.setVerifiedByList(registrationSupport.getEmployeeList());
        dto.setFinalizedByList(registrationSupport.getEmployeeList());

        return dto;
    }

    public ReportEntryDetailDto saveTestReport(ReportEntryDto request) {

        var testItem = entityValidationService.validatePatientTestDetails(request.getId());
        testItem.setReportText(request.getReportText())
                .setPreparedBy(StringUtils.isNotBlank(request.getPreparedBy())?request.getPreparedBy():testItem.getPreparedBy())
                .setPreparedAt(StringUtils.isNotBlank(request.getPreparedBy())? LocalDateTime.now():testItem.getPreparedAt())

                .setVerifiedBy(StringUtils.isNotBlank(request.getVerifiedBy())?request.getVerifiedBy():testItem.getVerifiedBy())
                .setVerifiedAt(StringUtils.isNotBlank(request.getVerifiedBy())?LocalDateTime.now():testItem.getVerifiedAt())

                .setFinalizedBy(StringUtils.isNotBlank(request.getFinalizedBy())?request.getFinalizedBy():testItem.getFinalizedBy())
                .setFinalizedAt(StringUtils.isNotBlank(request.getFinalizedBy())?LocalDateTime.now():testItem.getFinalizedAt())

                .setStatus(StringUtils.isNotBlank(request.getFinalizedBy())? PathologyStatusEnum.REPORT_FINALIZED.getValue():(StringUtils.isNotBlank(request.getVerifiedBy())?PathologyStatusEnum.REPORT_VERIFIED.getValue():PathologyStatusEnum.RESULT_ENTRY.getValue()));
        return PatientTestDetailTransformService.toReportEntryDetailDto(patientTestDetailRepository.save(testItem), new ReportEntryDetailDto());

    }
}
