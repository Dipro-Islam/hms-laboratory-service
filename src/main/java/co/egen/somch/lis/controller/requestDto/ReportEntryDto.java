package co.egen.somch.lis.controller.requestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ReportEntryDto {

    private String id;
    private String reportText;
    private String preparedBy;
    private String verifiedBy;
    private String finalizedBy;
}
