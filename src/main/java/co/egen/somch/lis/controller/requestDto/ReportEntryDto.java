package co.egen.somch.lis.controller.requestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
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
