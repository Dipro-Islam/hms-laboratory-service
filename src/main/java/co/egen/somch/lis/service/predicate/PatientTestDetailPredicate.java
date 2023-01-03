package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.PatientDetailsSearchDto;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class PatientTestDetailPredicate {
    private final static QPatientTestDetail Q_PATIENT_TEST_DETAIL = QPatientTestDetail.patientTestDetail;
    private final static QPatientTest Q_PATIENT_TEST = QPatientTest.patientTest;

    private final static QTestItem Q_TEST_ITEM = QTestItem.testItem;

    public PatientTestDetailPredicate() {
        super();
    }

    public static Predicate searchPatientTestDetail(PatientTestDetailSearchDto patientTestDetailSearchDto) {

        BooleanBuilder b = new BooleanBuilder();
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getSearchTerm())) {
            BooleanBuilder booleanBuilder = new BooleanBuilder();
            booleanBuilder.or(Q_PATIENT_TEST_DETAIL.testItem.departmentName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.testSample.sampleName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.patientName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionNcId.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.invoiceNcId.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.genderName.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.sampleCollection.barcodeUid.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.testItem.name.containsIgnoreCase(patientTestDetailSearchDto.getSearchTerm()));
            b.and(booleanBuilder);
        }
        if (Objects.nonNull(patientTestDetailSearchDto.getDepartmentInd())) {
            b.and(Q_PATIENT_TEST_DETAIL.departmentInd.equalsIgnoreCase(patientTestDetailSearchDto.getDepartmentInd()));
        }
        if (Objects.nonNull(patientTestDetailSearchDto.getStatus())) {
            b.and(Q_PATIENT_TEST_DETAIL.status.eq(patientTestDetailSearchDto.getStatus()));
        }
        if (Objects.nonNull(patientTestDetailSearchDto.getTestItemName())) {
            b.and(Q_PATIENT_TEST_DETAIL.testItem.name.containsIgnoreCase(patientTestDetailSearchDto.getTestItemName()));
        }
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientTestId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTestId.containsIgnoreCase(patientTestDetailSearchDto.getPatientTestId()));
        }
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getAdmissionNcId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTest.admissionNcId.containsIgnoreCase(patientTestDetailSearchDto.getAdmissionNcId()));
        }
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPatientNcId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTest.patientNcId.containsIgnoreCase(patientTestDetailSearchDto.getPatientNcId()));
        }
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getDepartmentId())) {
            b.and(Q_PATIENT_TEST_DETAIL.testItem.departmentId.eq(patientTestDetailSearchDto.getDepartmentId()));
        }
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getPrescriptionNcId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionNcId.containsIgnoreCase(patientTestDetailSearchDto.getPrescriptionNcId()));
        }
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getInvoiceNcId())) {
            b.and(Q_PATIENT_TEST.invoiceNcId.containsIgnoreCase(patientTestDetailSearchDto.getInvoiceNcId()));
        }
        if (StringUtils.isNotBlank(patientTestDetailSearchDto.getBarcode())) {
            b.and(Q_PATIENT_TEST_DETAIL.sampleCollection.barcodeUid.containsIgnoreCase(patientTestDetailSearchDto.getBarcode()));
        }
        if (Objects.nonNull(patientTestDetailSearchDto.getStartDate()) && Objects.nonNull(patientTestDetailSearchDto.getEndDate())) {
            b.and(Q_PATIENT_TEST_DETAIL.createdDate.between(patientTestDetailSearchDto.getStartDate(), patientTestDetailSearchDto.getEndDate()));
        }
        if ((null != patientTestDetailSearchDto.getStatus() && patientTestDetailSearchDto.getStatus().equals(0)) && (null != patientTestDetailSearchDto.getToDate() && null != patientTestDetailSearchDto.getFromDate())) {
            b.and(Q_PATIENT_TEST_DETAIL.createdDate.between(ConverterUtils.atStartOfDateTimeFromString(patientTestDetailSearchDto.getFromDate().split("T")[0], "yyyy-MM-dd"),
                    ConverterUtils.atEndOfDateTimeFromString(patientTestDetailSearchDto.getToDate().split("T")[0], "yyyy-MM-dd")
            ));
        }
        if ((null != patientTestDetailSearchDto.getStatus() && !patientTestDetailSearchDto.getStatus().equals(0))
                && (null != patientTestDetailSearchDto.getToDate() && null != patientTestDetailSearchDto.getFromDate())) {
            b.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(
                    ConverterUtils.atStartOfDateTimeFromString(patientTestDetailSearchDto.getFromDate().split("T")[0], "yyyy-MM-dd"),
                    ConverterUtils.atEndOfDateTimeFromString(patientTestDetailSearchDto.getToDate().split("T")[0], "yyyy-MM-dd")
            ));
        }
        if (null != patientTestDetailSearchDto.getDepartmentList() && patientTestDetailSearchDto.getDepartmentList().size() > 0) {
            b.and(Q_PATIENT_TEST_DETAIL.testItem.departmentName.in(patientTestDetailSearchDto.getDepartmentList()));
        }
        return b;
    }

    public static Predicate searchPatientTestDetail(PatientDetailsSearchDto patientDetailsSearchDto) {

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (!CollectionUtils.isEmpty(patientDetailsSearchDto.getDepartmentList()) && patientDetailsSearchDto.getDepartmentList().size() > 0) {
            booleanBuilder.and(Q_TEST_ITEM.departmentName.in(patientDetailsSearchDto.getDepartmentList()));
        }
        if (!CollectionUtils.isEmpty(patientDetailsSearchDto.getDepartmentIndList())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.departmentInd.in(patientDetailsSearchDto.getDepartmentIndList()));
        }
        // todo for PK search pls use eq
        if (StringUtils.isNotBlank(patientDetailsSearchDto.getDepartmentInd())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.departmentInd.equalsIgnoreCase(patientDetailsSearchDto.getDepartmentInd()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchDto.getPatientId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.patientTest.patientNcId.containsIgnoreCase(patientDetailsSearchDto.getPatientId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchDto.getPrescriptionId())) {
            booleanBuilder.and(Q_PATIENT_TEST.prescriptionNcId.containsIgnoreCase(patientDetailsSearchDto.getPrescriptionId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchDto.getAdmissionId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.patientTest.admissionId.containsIgnoreCase(patientDetailsSearchDto.getAdmissionId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchDto.getDepartmentName())) {
            booleanBuilder.and(Q_TEST_ITEM.departmentName.containsIgnoreCase(patientDetailsSearchDto.getDepartmentName()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchDto.getInvoiceNo())) {
            booleanBuilder.and(Q_PATIENT_TEST.invoiceNcId.containsIgnoreCase(patientDetailsSearchDto.getInvoiceNo()));
        }
        if (!CollectionUtils.isEmpty(patientDetailsSearchDto.getPathologyStatusEnumList()) && patientDetailsSearchDto.getPathologyStatusEnumList().size() > 0) {
            List<Integer> ints = new ArrayList<>();
            for (PathologyStatusEnum pathologyStatusEnum : patientDetailsSearchDto.getPathologyStatusEnumList()) {
                ints.add(pathologyStatusEnum.getValue());
            }
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.status.in(ints));
        }
        if (null != patientDetailsSearchDto.getFromDate() && null == patientDetailsSearchDto.getToDate()) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(ConverterUtils.atStartOfDateTimeFromString(patientDetailsSearchDto.getToDate().split("T")[0], "yyyy-MM-dd"),
                    LocalDateTime.now()));
        }
        if (null != patientDetailsSearchDto.getToDate() && null == patientDetailsSearchDto.getFromDate()) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(ConverterUtils.localDateTimeFromStartOfCounting(),
                    ConverterUtils.atEndOfDateTimeFromString(patientDetailsSearchDto.getToDate().split("T")[0], "yyyy-MM-dd")
            ));
        }
        if (null != patientDetailsSearchDto.getToDate() && null != patientDetailsSearchDto.getFromDate()) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(ConverterUtils.atStartOfDateTimeFromString(patientDetailsSearchDto.getFromDate().split("T")[0], "yyyy-MM-dd"),
                    ConverterUtils.atEndOfDateTimeFromString(patientDetailsSearchDto.getToDate().split("T")[0], "yyyy-MM-dd")
            ));
        }

        return booleanBuilder;
    }

    public static Predicate searchPatientTestDetailRadiology(PatientDetailsSearchRadiologyDto patientDetailsSearchRadiologyDto) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getPatientId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.patientTest.patientId.eq(patientDetailsSearchRadiologyDto.getPatientId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getPrescriptionId())) {
            booleanBuilder.and(Q_PATIENT_TEST.prescriptionNcId.eq(patientDetailsSearchRadiologyDto.getPrescriptionId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getAdmissionId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.patientTest.admissionId.eq(patientDetailsSearchRadiologyDto.getAdmissionId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getDepartmentName())) {
            booleanBuilder.and(Q_TEST_ITEM.departmentName.eq(patientDetailsSearchRadiologyDto.getDepartmentName()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getDepartmentId())) {
            booleanBuilder.and(Q_TEST_ITEM.departmentId.eq(patientDetailsSearchRadiologyDto.getDepartmentId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getAdmissionId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.invoiceDetailId.eq(patientDetailsSearchRadiologyDto.getInvoiceNo()));
        }
        if (null != patientDetailsSearchRadiologyDto.getStatus()) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.status.eq(patientDetailsSearchRadiologyDto.getStatus().getValue()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getAdmissionNcId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.patientTest.admissionNcId.eq(patientDetailsSearchRadiologyDto.getAdmissionNcId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getPatientNcId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.patientTest.patientNcId.eq(patientDetailsSearchRadiologyDto.getPatientNcId()));
        }
        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getPrescriptionNcId())) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionNcId.eq(patientDetailsSearchRadiologyDto.getPrescriptionNcId()));
        }
//        if (StringUtils.isNotBlank(patientDetailsSearchRadiologyDto.getDepartmentId())) {
//            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.departmentId.eq(patientDetailsSearchRadiologyDto.getDepartmentId()));
//        }
        if (null != patientDetailsSearchRadiologyDto.getDateFrom() && null == patientDetailsSearchRadiologyDto.getDateTo()) {
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(ConverterUtils.atStartOfDateTimeFromString(patientDetailsSearchRadiologyDto.getDateTo().split("T")[0], "yyyy-MM-dd"),
                    LocalDateTime.now()));
        }
        if (null != patientDetailsSearchRadiologyDto.getDateTo() && null == patientDetailsSearchRadiologyDto.getDateFrom()) {
            if (patientDetailsSearchRadiologyDto.getStatus().getValue() == 0) {
                booleanBuilder.and(Q_PATIENT_TEST_DETAIL.createdDate.between(ConverterUtils.localDateTimeFromStartOfCounting(),
                        ConverterUtils.atEndOfDateTimeFromString(patientDetailsSearchRadiologyDto.getDateTo().split("T")[0], "yyyy-MM-dd")
                ));
            } else {
                booleanBuilder.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(ConverterUtils.localDateTimeFromStartOfCounting(),
                        ConverterUtils.atEndOfDateTimeFromString(patientDetailsSearchRadiologyDto.getDateTo().split("T")[0], "yyyy-MM-dd")
                ));
            }
        }
        if (null != patientDetailsSearchRadiologyDto.getDateTo() && null != patientDetailsSearchRadiologyDto.getDateFrom()) {
            if (patientDetailsSearchRadiologyDto.getStatus().getValue() == 0) {
                booleanBuilder.and(Q_PATIENT_TEST_DETAIL.createdDate.between(ConverterUtils.atStartOfDateTimeFromString(patientDetailsSearchRadiologyDto.getDateFrom().split("T")[0], "yyyy-MM-dd"),
                        ConverterUtils.atEndOfDateTimeFromString(patientDetailsSearchRadiologyDto.getDateTo().split("T")[0], "yyyy-MM-dd")
                ));
            } else {
                booleanBuilder.and(Q_PATIENT_TEST_DETAIL.collectedAt.between(ConverterUtils.atStartOfDateTimeFromString(patientDetailsSearchRadiologyDto.getDateFrom().split("T")[0], "yyyy-MM-dd"),
                        ConverterUtils.atEndOfDateTimeFromString(patientDetailsSearchRadiologyDto.getDateTo().split("T")[0], "yyyy-MM-dd")
                ));
            }
        }

        return booleanBuilder;
    }


    public static Predicate getPatientTestDetail(List<String> ids) {
        BooleanBuilder b = new BooleanBuilder();

        if (ids.size() > 0) {
            b.and(Q_PATIENT_TEST_DETAIL.id.in(ids));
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
            booleanBuilder.and(Q_PATIENT_TEST_DETAIL.reportUUID.eq(uuid));
        }
        return booleanBuilder;
    }
}
