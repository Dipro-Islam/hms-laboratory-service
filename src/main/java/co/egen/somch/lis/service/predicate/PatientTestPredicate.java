package co.egen.somch.lis.service.predicate;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.entity.QPatientTest;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;

public class PatientTestPredicate {
    private final static QPatientTest qPatientTest = QPatientTest.patientTest;

    public PatientTestPredicate() {
        super();
    }

    public static Predicate searchPatientTest(PatientTestDto patientTestDto) {
        BooleanBuilder b = new BooleanBuilder();

        if (StringUtils.isNotBlank(patientTestDto.getAdmissionNcId())) {
            b.or(qPatientTest.admissionNcId.containsIgnoreCase(patientTestDto.getAdmissionNcId()));
        }
        if (StringUtils.isNotBlank(patientTestDto.getInvoiceNcId())) {
            b.or(qPatientTest.invoiceNcId.containsIgnoreCase(patientTestDto.getInvoiceNcId()));
        }
        if (StringUtils.isNotBlank(patientTestDto.getPrescriptionNcId())) {
            b.or(qPatientTest.prescriptionNcId.containsIgnoreCase(patientTestDto.getPrescriptionNcId()));
        }
        if (StringUtils.isNotBlank(patientTestDto.getPatientNcId())) {
            b.or(qPatientTest.patientNcId.containsIgnoreCase(patientTestDto.getPatientNcId()));
        }

        if (StringUtils.isNotBlank(patientTestDto.getSearchTerm())) {
            b.or(qPatientTest.patientNcId.containsIgnoreCase(patientTestDto.getSearchTerm()))
                    .or(qPatientTest.invoiceNcId.containsIgnoreCase(patientTestDto.getSearchTerm()))
                    .or(qPatientTest.admissionNcId.containsIgnoreCase(patientTestDto.getSearchTerm()))
                    .or(qPatientTest.prescriptionNcId.containsIgnoreCase(patientTestDto.getSearchTerm()))
                    .or(qPatientTest.patientName.containsIgnoreCase(patientTestDto.getSearchTerm()))
                    .or(qPatientTest.genderName.containsIgnoreCase(patientTestDto.getSearchTerm()));
        }

        return b;
    }

}
