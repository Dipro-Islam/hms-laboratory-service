package co.egen.somch.lis.service.reportEntryService;

import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.lis.controller.requestDto.ReportEntryDto;
import co.egen.somch.lis.dto.ReportEntryDetailDto;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.PatientTestResultRepository;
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
    private final PatientTestResultRepository patientTestResultRepository;

    @Transactional
    public ReportEntryDetailDto getPatientTest(String id) {

        JPAQuery<PatientTestResult> query = new JPAQuery<>(entityManager);
        QPatientTest pt = QPatientTest.patientTest;
        QPatientTestDetail ptd = QPatientTestDetail.patientTestDetail;
        QTestItem ti = QTestItem.testItem;
        QSampleCollection sc = QSampleCollection.sampleCollection;
        QPatientTestResult ptr = QPatientTestResult.patientTestResult;


        var patientTestResult = query.from(ptr)
                .innerJoin(ptr.patientTestDetail, ptd)
                .leftJoin(ptd.patientTest, pt).fetchJoin()
                .leftJoin(ptd.testItem, ti).fetchJoin()
                .leftJoin(ptd.sampleCollection, sc).fetchJoin()
                .where(ptd.id.eq(id))
                .fetchOne();

        ReportEntryDetailDto dto = PatientTestDetailTransformService.toReportEntryDetailDto(patientTestResult, new ReportEntryDetailDto());
        dto.setPreparedBy(ObjectUtils.isNotEmpty(dto.getPreparedBy()) ? dto.getPreparedBy() : currentEmployeeProvider.getCurrentEmployee().getUserId());
        //dto.setPreparedByName(registrationSupport.getEmployeeName(dto.getPreparedBy()));
        //dto.setVerifiedByName(ObjectUtils.isNotEmpty(dto.getVerifiedBy())?registrationSupport.getEmployeeName(dto.getVerifiedBy()):null);
        //dto.setFinalizedByName(ObjectUtils.isNotEmpty(dto.getFinalizedBy())?registrationSupport.getEmployeeName(dto.getFinalizedBy()):null);
        dto.setVerifiedByList(registrationSupport.getEmployeeList());
        dto.setFinalizedByList(registrationSupport.getEmployeeList());

        return dto;
    }

    public ReportEntryDetailDto saveTestReport(ReportEntryDto request) {

        var patientTestResult = entityValidationService.validatePatientTestResult(request.getId());
        var patientTestDetail = entityValidationService.validatePatientTestDetails(patientTestResult.getPatientTestDetailId());

        patientTestDetail
                .setPreparedBy(StringUtils.isNotBlank(request.getPreparedBy()) ? request.getPreparedBy() : patientTestDetail.getPreparedBy())
                .setPreparedAt(StringUtils.isNotBlank(request.getPreparedBy()) ? LocalDateTime.now() : patientTestDetail.getPreparedAt())

                .setVerifiedBy(StringUtils.isNotBlank(request.getVerifiedBy()) ? request.getVerifiedBy() : patientTestDetail.getVerifiedBy())
                .setVerifiedAt(StringUtils.isNotBlank(request.getVerifiedBy()) ? LocalDateTime.now() : patientTestDetail.getVerifiedAt())

                .setFinalizedBy(StringUtils.isNotBlank(request.getFinalizedBy()) ? request.getFinalizedBy() : patientTestDetail.getFinalizedBy())
                .setFinalizedAt(StringUtils.isNotBlank(request.getFinalizedBy()) ? LocalDateTime.now() : patientTestDetail.getFinalizedAt())

                .setStatus(StringUtils.isNotBlank(request.getFinalizedBy()) ? PathologyStatusEnum.REPORT_FINALIZED.getValue() : (StringUtils.isNotBlank(request.getVerifiedBy()) ? PathologyStatusEnum.REPORT_VERIFIED.getValue() : PathologyStatusEnum.RESULT_ENTRY.getValue()));
                patientTestDetailRepository.save(patientTestDetail);

        patientTestResult.setReportText(request.getReportText());

        return PatientTestDetailTransformService.toReportEntryDetailDto(patientTestResultRepository.save(patientTestResult), new ReportEntryDetailDto());

    }
}
