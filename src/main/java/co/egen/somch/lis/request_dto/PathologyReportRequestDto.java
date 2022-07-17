package co.egen.somch.lis.request_dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PathologyReportRequestDto {

    private String patientTestId;
    private String testItemId;
}
