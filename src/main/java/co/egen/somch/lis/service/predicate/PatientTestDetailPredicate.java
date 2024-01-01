package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.PatientDetailsSearchRadiologyDto;
import co.egen.somch.lis.dto.PatientTestDetailSearchDto;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.utils.ConverterUtils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class PatientTestDetailPredicate {

  private final static QPatientTestDetail Q_PATIENT_TEST_DETAIL = QPatientTestDetail.patientTestDetail;
  private final static QPatientTest Q_PATIENT_TEST = QPatientTest.patientTest;
  private final static QTestItem Q_TEST_Item = QTestItem.testItem;

  public static Predicate searchPatientTestDetail(PatientTestDetailSearchDto patientTestDetailSearchDto) {

    BooleanBuilder b = new BooleanBuilder();
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getSearchTerm())) {
      BooleanBuilder booleanBuilder = new BooleanBuilder();
      booleanBuilder
        .or(Q_PATIENT_TEST_DETAIL.testItem.departmentName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.testSample.sampleName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.patientTest.patientName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionNcId.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.patientTest.invoiceNcId.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.patientTest.patientNcId.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.patientTest.genderName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.sampleCollection.barcodeUid.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
        .or(Q_PATIENT_TEST_DETAIL.testItem.name.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()));
      b.and(booleanBuilder);
    }
    if (Objects.nonNull(patientTestDetailSearchDto.getTestItemId())) {
      b.and(Q_PATIENT_TEST_DETAIL.testItemId.eq(patientTestDetailSearchDto.getTestItemId()));
    }
    if (Objects.nonNull(patientTestDetailSearchDto.getPatientTestDetailId())) {
      b.and(Q_PATIENT_TEST_DETAIL.id.eq(patientTestDetailSearchDto.getPatientTestDetailId()));
    }

    if (Objects.nonNull(patientTestDetailSearchDto.getTestItemName())) {
      b.and(Q_PATIENT_TEST_DETAIL.testItem.name.containsIgnoreCase(patientTestDetailSearchDto.getTestItemName()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientTestId())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTestId.containsIgnoreCase(patientTestDetailSearchDto.getPatientTestId()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getPatientTestIdList())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTestId.in(patientTestDetailSearchDto.getPatientTestIdList()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPrescriptionInvestigationId())) {
      b.and(Q_PATIENT_TEST_DETAIL.prescriptionInvestigationId.eq(patientTestDetailSearchDto.getPrescriptionInvestigationId()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getPrescriptionInvestigationIdList())) {
      b.and(Q_PATIENT_TEST_DETAIL.prescriptionInvestigationId.in(patientTestDetailSearchDto.getPrescriptionInvestigationIdList()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getAdmissionId())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTest.admissionId.eq(patientTestDetailSearchDto.getAdmissionId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getAdmissionNcId())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTest.admissionNcId.containsIgnoreCase(patientTestDetailSearchDto.getAdmissionNcId()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getPathologyStatusEnumList())) {
      b.and(Q_PATIENT_TEST_DETAIL.status.in(patientTestDetailSearchDto.getPathologyStatusEnumList()));
    }
    if (!Objects.isNull(patientTestDetailSearchDto.getPathologyStatusEnumKey())) {
      b.and(Q_PATIENT_TEST_DETAIL.status.eq(patientTestDetailSearchDto.getPathologyStatusEnumKey()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientId())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTest.patientId.containsIgnoreCase(patientTestDetailSearchDto.getPatientId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientNcId())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTest.patientNcId.containsIgnoreCase(patientTestDetailSearchDto.getPatientNcId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPrescriptionNcId())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionNcId.containsIgnoreCase(patientTestDetailSearchDto.getPrescriptionNcId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPrescriptionId())) {
      b.and(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionId.containsIgnoreCase(patientTestDetailSearchDto.getPrescriptionId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getInvoiceNcId())) {
      b.and(Q_PATIENT_TEST.invoiceNcId.containsIgnoreCase(patientTestDetailSearchDto.getInvoiceNcId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getBarcode())) {
      b.and(Q_PATIENT_TEST_DETAIL.sampleCollection.barcodeUid.containsIgnoreCase(patientTestDetailSearchDto.getBarcode()));
    }
    if (Objects.nonNull(patientTestDetailSearchDto.getFromDate()) && Objects.nonNull(patientTestDetailSearchDto.getToDate())) {
      b.and(Q_PATIENT_TEST_DETAIL.createdDate.between(patientTestDetailSearchDto.getFromDate(), patientTestDetailSearchDto.getToDate()));
    }
    if (Objects.nonNull(patientTestDetailSearchDto.getFromDateCollectedAt()) && Objects.nonNull(patientTestDetailSearchDto.getToDateCollectedAt())) {
      b.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(patientTestDetailSearchDto.getFromDateCollectedAt(), patientTestDetailSearchDto.getToDateCollectedAt()));
    }
    if (Objects.nonNull(patientTestDetailSearchDto.getFromDateForReportFinalized()) && Objects.nonNull(patientTestDetailSearchDto.getToDateForReportFinalized())) {
      b.and(Q_PATIENT_TEST_DETAIL.finalizedAt.between(patientTestDetailSearchDto.getFromDateForReportFinalized(), patientTestDetailSearchDto.getToDateForReportFinalized()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getDepartmentId())) {
      b.and(Q_PATIENT_TEST_DETAIL.departmentId.eq(patientTestDetailSearchDto.getDepartmentId()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getDepartmentIdList())) {
      b.and(Q_PATIENT_TEST_DETAIL.departmentId.in(patientTestDetailSearchDto.getDepartmentIdList()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getReportNcId())) {
      b.and(Q_PATIENT_TEST_DETAIL.reportNcId.eq(patientTestDetailSearchDto.getReportNcId()));
    }
    if (!Objects.isNull(patientTestDetailSearchDto.getInvoiceCreationSource())) {
      b.and(Q_PATIENT_TEST.invoiceCreationSourceKey.eq(patientTestDetailSearchDto.getInvoiceCreationSource()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getInvoiceCreationSourceList())) {
      b.and(Q_PATIENT_TEST.invoiceCreationSourceKey.in(patientTestDetailSearchDto.getInvoiceCreationSourceList()));
    }
    return b;
  }

  public static Predicate getPatientTestDetail(String id) {
    BooleanBuilder b = new BooleanBuilder();
    if (StringUtils.isNotBlank(id)) {
      b.and(Q_PATIENT_TEST_DETAIL.id.eq(id));
    }
    return b;
  }

  public static Predicate getPatientTestDetailByUUID(String uuid) {
    BooleanBuilder booleanBuilder = new BooleanBuilder();
    if (StringUtils.isNotBlank(uuid)) {
      booleanBuilder.and(Q_PATIENT_TEST_DETAIL.reportNcId.eq(uuid));
    }
    return booleanBuilder;
  }

  public static Predicate patientTestDetailForEhrPredicate(PatientTestDetailSearchDto patientTestDetailSearchDto) {
    BooleanBuilder booleanBuilder = new BooleanBuilder();
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientNcId())) {
      booleanBuilder.and(Q_PATIENT_TEST.patientNcId.eq(patientTestDetailSearchDto.getPatientNcId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientId())) {
      booleanBuilder.and(Q_PATIENT_TEST.patientId.eq(patientTestDetailSearchDto.getPatientId()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getPrescriptionIdList())) {
      booleanBuilder.and(Q_PATIENT_TEST.prescriptionId.in(patientTestDetailSearchDto.getPrescriptionIdList()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getPrescriptionNcIdList())) {
      booleanBuilder.and(Q_PATIENT_TEST.prescriptionNcId.in(patientTestDetailSearchDto.getPrescriptionNcIdList()));
    }
    return booleanBuilder;
  }

  public static Predicate patientTestDetailWithTestAndTestResultPredicate(PatientTestDetailSearchDto patientTestDetailSearchDto) {
    BooleanBuilder booleanBuilder = new BooleanBuilder();
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientNcId())) {
      booleanBuilder.and(Q_PATIENT_TEST.patientNcId.eq(patientTestDetailSearchDto.getPatientNcId()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientId())) {
      booleanBuilder.and(Q_PATIENT_TEST.patientId.eq(patientTestDetailSearchDto.getPatientId()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getPrescriptionIdList())) {
      booleanBuilder.and(Q_PATIENT_TEST.prescriptionId.in(patientTestDetailSearchDto.getPrescriptionIdList()));
    }
    if (!CollectionUtils.isEmpty(patientTestDetailSearchDto.getPrescriptionNcIdList())) {
      booleanBuilder.and(Q_PATIENT_TEST.prescriptionNcId.in(patientTestDetailSearchDto.getPrescriptionNcIdList()));
    }
    if (StringUtils.isNotBlank(patientTestDetailSearchDto.getTestItemId())) {
      booleanBuilder.and(Q_TEST_Item.id.eq(patientTestDetailSearchDto.getTestItemId()));
    }
    return booleanBuilder;
  }
}
