package co.egen.somch.lis.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
//todo no need
public class TestDetailSearchDto {

    private String search;
    private String testNameOrCodeParam;
    private String prescriptionNcId;
}
