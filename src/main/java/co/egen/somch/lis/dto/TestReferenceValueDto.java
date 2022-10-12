package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class TestReferenceValueDto extends SearchDto {
    private String id;

    private TestItemAttributeDto testItemAttributeDto;

    private String testItemAttributeId; // foreign key test item attribute id

    private String gender;

    private Long refGroupPkNo;

    private String normalResult;

    private String comparisonOperator;

    private Double lowResult;

    private Double highResult;

    private Double lowCriticalResult;

    private Double highCriticalResult;

    private Double analyzerdtlNo;

    private Double lowAgeYy;

    private Double lowAgeMm;

    private Double lowAgeDd;

    private Double highAgeYy;

    private Double highAgeMm;

    private Long highAgeDd;
}
