package co.egen.somch.lis.service.reportEntryService;

import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.AgeUtil;
import co.egen.somch.lis.controller.requestDto.ReportEntryDto;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.ReportEntryDetailDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.projection.QReportEntryDetailProjection;
import co.egen.somch.lis.projection.ReportEntryDetailProjection;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDate;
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

        JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
        QPatientTest pt = QPatientTest.patientTest;
        QPatientTestDetail ptd = QPatientTestDetail.patientTestDetail;
        QTestItem ti = QTestItem.testItem;
        QSampleCollection sc = QSampleCollection.sampleCollection;

        var patientTestDetail = query.from(ptd)
                .innerJoin(ptd.patientTest, pt).fetchJoin()
                .innerJoin(ptd.testItem, ti).fetchJoin()
                .innerJoin(ptd.sampleCollection, sc).fetchJoin()
                .where(ptd.id.eq(id))
                .fetchOne();

        ReportEntryDetailDto dto = PatientTestDetailTransformService.toReportEntryDetailDto(patientTestDetail, new ReportEntryDetailDto());
        dto.setPreparedBy(ObjectUtils.isNotEmpty(dto.getPreparedBy()) ? dto.getPreparedBy() : currentEmployeeProvider.getCurrentEmployee().getId());
        dto.setPreparedByName(registrationSupport.getEmployeeName(dto.getPreparedBy()));
        dto.setVerifiedByName(ObjectUtils.isNotEmpty(dto.getVerifiedBy()) ? registrationSupport.getEmployeeName(dto.getVerifiedBy()) : null);
        dto.setFinalizedByName(ObjectUtils.isNotEmpty(dto.getFinalizedBy()) ? registrationSupport.getEmployeeName(dto.getFinalizedBy()) : null);
        dto.setVerifiedByList(registrationSupport.getEmployeeList());
        dto.setFinalizedByList(registrationSupport.getEmployeeList());

        return dto;
    }

    @Transactional
    public ReportEntryDetailDto saveTestReport(ReportEntryDto reportEntryDto) {

        var patientTestDetail = entityValidationService.validatePatientTestDetail(reportEntryDto.getId());
        patientTestDetail.setReportText(reportEntryDto.getReportText())
                .setPreparedBy(StringUtils.isNotBlank(reportEntryDto.getPreparedBy()) ? reportEntryDto.getPreparedBy() : patientTestDetail.getPreparedBy())
                .setPreparedAt(StringUtils.isNotBlank(reportEntryDto.getPreparedBy()) ? LocalDateTime.now() : patientTestDetail.getPreparedAt())

                .setVerifiedBy(StringUtils.isNotBlank(reportEntryDto.getVerifiedBy()) ? reportEntryDto.getVerifiedBy() : patientTestDetail.getVerifiedBy())
                .setVerifiedAt(StringUtils.isNotBlank(reportEntryDto.getVerifiedBy()) ? LocalDateTime.now() : patientTestDetail.getVerifiedAt())

                .setFinalizedBy(StringUtils.isNotBlank(reportEntryDto.getFinalizedBy()) ? reportEntryDto.getFinalizedBy() : patientTestDetail.getFinalizedBy())
                .setFinalizedAt(StringUtils.isNotBlank(reportEntryDto.getFinalizedBy()) ? LocalDateTime.now() : patientTestDetail.getFinalizedAt())

                .setStatus(StringUtils.isNotBlank(reportEntryDto.getFinalizedBy()) ? PathologyStatusEnum.REPORT_FINALIZED : (StringUtils.isNotBlank(reportEntryDto.getVerifiedBy()) ? PathologyStatusEnum.REPORT_VERIFIED : PathologyStatusEnum.RESULT_ENTRY));
        PatientTestDetail patientTestDetail1 = patientTestDetailRepository.save(patientTestDetail);

        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestSample qTestSample = QTestSample.testSample;

        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
        query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testSample, qTestSample)
                .leftJoin(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest)
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
                .where(PatientTestDetailPredicate.getPatientTestDetail(patientTestDetail1.getId()));

        ReportEntryDetailProjection reportEntryDetailProjection = query.select(new QReportEntryDetailProjection(
                qPatientTestDetail.id,
                qTestItem.departmentName,
                qTestItem.id,
                qTestItem.name,
                qPatientTest.patientNcId,
                qPatientTest.patientName,
                qPatientTest.genderName,
                qPatientTest.dob,
                qPatientTest.invoiceNcId,
                qPatientTest.prescriptionNcId,
                qPatientTest.admissionNcId,
                qSampleCollection.barcodeUid,
                qPatientTestDetail.reportText,
                qPatientTestDetail.status,
                qPatientTestDetail.preparedBy,
                qPatientTestDetail.verifiedBy,
                qPatientTestDetail.finalizedBy
        )).fetchOne();

        return ReportEntryDetailDto.builder()
                .id(reportEntryDetailProjection.getId())
                .departmentName(reportEntryDetailProjection.getDepartmentName())
                .testItemId(reportEntryDetailProjection.getTestItemId())
                .itemName(reportEntryDetailProjection.getItemName())
                .patientNcId(reportEntryDetailProjection.getPatientNcId())
                .patientName(reportEntryDetailProjection.getPatientName())
                .genderName(reportEntryDetailProjection.getGenderName())
                .patientAge(null != reportEntryDetailProjection.getDob() ? AgeUtil.getAge(reportEntryDetailProjection.getDob(), LocalDate.now(), AgeUtil.AGE_SHORT_FORMATTER) : "")
                .invoiceNcId(reportEntryDetailProjection.getInvoiceNcId())
                .prescriptionNcId(reportEntryDetailProjection.getPrescriptionNcId())
                .admissionNcId(reportEntryDetailProjection.getAdmissionNcId())
                .barcodeNcId(reportEntryDetailProjection.getBarcodeNcId())
                .reportText(reportEntryDetailProjection.getReportText())
                .status(reportEntryDetailProjection.getStatus())
                .preparedBy(reportEntryDetailProjection.getPreparedBy())
                .verifiedBy(reportEntryDetailProjection.getVerifiedBy())
                .finalizedBy(reportEntryDetailProjection.getFinalizedBy())
                .build();
    }


    @Transactional
    public PatientTestDetailDto resultEntryOnPatientTestDetail(PatientTestDetailDto patientTestDetailDto) {
        var patientTestDetailFromDb = entityValidationService.validatePatientTestDetail(patientTestDetailDto.getId());
        patientTestDetailFromDb.setReportText(patientTestDetailDto.getReportText());
        patientTestDetailFromDb.setPrintedAt(LocalDateTime.now());
        patientTestDetailFromDb.setPrintedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
        patientTestDetailFromDb.setPrintedBy(currentEmployeeProvider.getCurrentEmployee().getId());

        if (!StringUtils.isEmpty(patientTestDetailDto.getPreparedBy())) {
            patientTestDetailFromDb.setPreparedBy(patientTestDetailDto.getPreparedBy());
            patientTestDetailFromDb.setPreparedByName(patientTestDetailDto.getPreparedByName());
            patientTestDetailFromDb.setPreparedAt(LocalDateTime.now());
            patientTestDetailFromDb.setStatus(PathologyStatusEnum.RESULT_ENTRY);
        }
        if (!StringUtils.isEmpty(patientTestDetailDto.getVerifiedBy())) {
            patientTestDetailFromDb.setVerifiedBy(patientTestDetailDto.getVerifiedBy());
            patientTestDetailFromDb.setVerifiedByName(patientTestDetailDto.getVerifiedByName());
            patientTestDetailFromDb.setVerifiedAt(LocalDateTime.now());
            patientTestDetailFromDb.setStatus(PathologyStatusEnum.REPORT_VERIFIED);
        }
        if (!StringUtils.isEmpty(patientTestDetailDto.getFinalizedBy())) {
            patientTestDetailFromDb.setFinalizedBy(patientTestDetailDto.getFinalizedBy());
            patientTestDetailFromDb.setFinalizedByName(patientTestDetailDto.getFinalizedByName());
            patientTestDetailFromDb.setFinalizedAt(LocalDateTime.now());
            patientTestDetailFromDb.setStatus(PathologyStatusEnum.REPORT_FINALIZED);
        }
        return PatientTestDetailTransformService.toPatientTestDetailDto(this.patientTestDetailRepository.save(patientTestDetailFromDb));
    }
}
