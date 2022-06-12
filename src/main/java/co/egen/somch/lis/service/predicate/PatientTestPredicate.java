package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.entity.QPatientTest;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class PatientTestPredicate {
    private final static QPatientTest qPatientTest = QPatientTest.patientTest;

    public PatientTestPredicate() {
        super();
    }

    public static Predicate searchPatientTest(PatientTestDto patientTestDto) {
        BooleanBuilder b = new BooleanBuilder();

        if(StringUtils.isNotBlank(patientTestDto.getAdmissionNcId())||StringUtils.isNotBlank(patientTestDto.getInvoiceNcId())
                || StringUtils.isNotBlank(patientTestDto.getPrescriptionNcId())) {
            b.or(qPatientTest.admissionNcId.containsIgnoreCase(patientTestDto.getAdmissionNcId()))
                    .or(qPatientTest.invoiceNcId.containsIgnoreCase(patientTestDto.getInvoiceNcId()))
                    .or(qPatientTest.prescriptionNcId.containsIgnoreCase(patientTestDto.getPrescriptionNcId()));
        }
        return b;
    }

}
