package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.ResultEntrySearchDto;
import co.egen.somch.lis.entity.QPatientTestDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Objects;


public class PatientTestDetailPredicate {
    private final static QPatientTestDetail Q_PATIENT_TEST_DETAIL = QPatientTestDetail.patientTestDetail;

    public PatientTestDetailPredicate() {
        super();
    }

    public static Predicate searchPatientTestDetail(PatientTestDetailDto patientTestDetailDto) {
        BooleanBuilder b = new BooleanBuilder();
        if(StringUtils.isNotBlank(patientTestDetailDto.getSearchTerm())) {
            b.or(Q_PATIENT_TEST_DETAIL.testItem.departmentName.containsIgnoreCase(patientTestDetailDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.testSample.sampleName.containsIgnoreCase(patientTestDetailDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.patientName.containsIgnoreCase(patientTestDetailDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionNcId.containsIgnoreCase(patientTestDetailDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.invoiceNcId.containsIgnoreCase(patientTestDetailDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.invoiceNcId.containsIgnoreCase(patientTestDetailDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.patientTest.genderName.containsIgnoreCase(patientTestDetailDto.getSearchTerm()))
                    .or(Q_PATIENT_TEST_DETAIL.testItem.itemName.containsIgnoreCase(patientTestDetailDto.getSearchTerm()));

        }

        if(Objects.nonNull(patientTestDetailDto.getStatus())) {
            b.and(Q_PATIENT_TEST_DETAIL.status.eq(patientTestDetailDto.getStatus()));
        }

        if(StringUtils.isNotBlank(patientTestDetailDto.getPatientTestId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTestId.containsIgnoreCase(patientTestDetailDto.getPatientTestId()));
        }

        if(StringUtils.isNotBlank(patientTestDetailDto.getAdmissionNcId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTest.admissionNcId.containsIgnoreCase(patientTestDetailDto.getAdmissionNcId()));
        }

        if(StringUtils.isNotBlank(patientTestDetailDto.getPatientNcId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTest.patientNcId.containsIgnoreCase(patientTestDetailDto.getPatientNcId()));
        }

        if(StringUtils.isNotBlank(patientTestDetailDto.getPrescriptionNcId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionNcId.containsIgnoreCase(patientTestDetailDto.getPrescriptionNcId()));
        }

        if(StringUtils.isNotBlank(patientTestDetailDto.getInvoiceNcId())) {
            b.and(Q_PATIENT_TEST_DETAIL.patientTest.invoiceNcId.containsIgnoreCase(patientTestDetailDto.getInvoiceNcId()));
        }

        if(StringUtils.isNotBlank(patientTestDetailDto.getBarcode())) {
            b.and(Q_PATIENT_TEST_DETAIL.sampleCollection.barcodeUid.containsIgnoreCase(patientTestDetailDto.getBarcode()));
        }

        if (Objects.nonNull(patientTestDetailDto.getStartDate()) && Objects.nonNull(patientTestDetailDto.getEndDate())) {
            b.and(Q_PATIENT_TEST_DETAIL.createdDate.between(patientTestDetailDto.getStartDate(), patientTestDetailDto.getEndDate()));
        }

        return b;
    }

    public static Predicate searchPatientTestDetailForResultEntryForm(ResultEntrySearchDto resultEntrySearchDto) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(resultEntrySearchDto.getPatientId())) {
            booleanBuilder.or(Q_PATIENT_TEST_DETAIL.patientTest.patientId.eq(resultEntrySearchDto.getPatientId()));
        }
        if (StringUtils.isNotBlank(resultEntrySearchDto.getPrescriptionId())) {
            booleanBuilder.or(Q_PATIENT_TEST_DETAIL.patientTest.prescriptionId.eq(resultEntrySearchDto.getPrescriptionId()));
        }
        if (StringUtils.isNotBlank(resultEntrySearchDto.getAdmissionId())) {
            booleanBuilder.or(Q_PATIENT_TEST_DETAIL.patientTest.admissionId.eq(resultEntrySearchDto.getAdmissionId()));
        }
        if (StringUtils.isNotBlank(resultEntrySearchDto.getDepartmentName())) {
            booleanBuilder.or(Q_PATIENT_TEST_DETAIL.testItem.departmentName.eq(resultEntrySearchDto.getDepartmentName()));
        }
        if (StringUtils.isNotBlank(resultEntrySearchDto.getAdmissionId())) {
            booleanBuilder.or(Q_PATIENT_TEST_DETAIL.invoiceDetailId.eq(resultEntrySearchDto.getInvoiceNo()));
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
}
