package co.egen.somch.lis.dto;

import co.egen.somch.lis.projection.PatientTestResultProjectionTwo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor

public class PatientTestResultPreviewReportDto {
    TestTemplateDto testTemplateDto;
    List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos;
    PatientTestDto patientTestDto;
}