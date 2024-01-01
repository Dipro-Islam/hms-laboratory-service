package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.entity.PatientTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class PatientTestTransformService {
    public static PatientTestDto toPatientTestDto(PatientTest patientTest, PatientTestDto patientTestDto) {
        return patientTestDto.setId(patientTest.getId())
                .setAdmissionId(patientTest.getAdmissionId())
                .setAdmissionNcId(patientTest.getAdmissionNcId())
                .setPatientId(patientTest.getPatientId())
                .setPatientNcId(patientTest.getPatientNcId())
                .setGenderId(patientTest.getGenderId())
                .setGenderName(patientTest.getGenderName())
                .setInvoiceId(patientTest.getInvoiceId())
                .setInvoiceNcId(patientTest.getInvoiceNcId())
                .setInvoiceDate(patientTest.getInvoiceDate())
                .setPatientName(patientTest.getPatientName())
                .setPrescriptionId(patientTest.getPrescriptionId())
                .setPrescriptionNcId(patientTest.getPrescriptionNcId());
    }

    public static List<PatientTestDto> toPatientTestDtoList(List<PatientTest> patientTests, List<PatientTestDto> patientTestDtoList) {
        patientTests.forEach(patientTestDetail -> {
            patientTestDtoList.add(toPatientTestDto(patientTestDetail, new PatientTestDto()));
        });
        return patientTestDtoList;
    }

    public static Page<PatientTestDto> toPatientTestDtoPage(Page<PatientTest> patientTestPage, Pageable pageable) {
        List<PatientTestDto> patientTestDtoList = new ArrayList<>();
        return new PageImpl<>(toPatientTestDtoList(patientTestPage.getContent(), patientTestDtoList), pageable, patientTestPage.getTotalElements());
    }

    public static PatientTestDto patientTestDto(PatientTest patientTest) {
        PatientTestDto patientTestDto = new PatientTestDto();
        patientTestDto.setId(patientTest.getId());
        patientTestDto.setInvoiceId(patientTest.getInvoiceId());
        patientTestDto.setInvoiceNcId(patientTest.getInvoiceNcId());
        patientTestDto.setPrescriptionNcId(patientTest.getPrescriptionNcId());
        patientTestDto.setAdmissionId(patientTest.getAdmissionId());
        patientTestDto.setAdmissionNcId(patientTest.getAdmissionNcId());
        patientTestDto.setDob(patientTest.getDob());
        patientTestDto.setPatientId(patientTest.getPatientId());
        patientTestDto.setPatientNcId(patientTest.getPatientNcId());
        patientTestDto.setPatientName(patientTest.getPatientName());
        patientTestDto.setGenderId(patientTest.getGenderId());
        patientTestDto.setGenderName(patientTest.getGenderName());
        patientTestDto.setPrescriptionId(patientTest.getPrescriptionId());
        patientTestDto.setInvoiceDate(patientTest.getInvoiceDate());
        patientTestDto.setDob(patientTest.getDob());
        patientTestDto.setContactNo(patientTest.getContactNo());
        patientTestDto.setAdmissionNcId(patientTest.getAdmissionNcId());
        patientTestDto.setBedId(patientTest.getBedId());
        patientTestDto.setBedName(patientTest.getBedName());
        patientTestDto.setWardId(patientTest.getWardId());
        patientTestDto.setWardName(patientTest.getWardName());

        return patientTestDto;

    }
}
