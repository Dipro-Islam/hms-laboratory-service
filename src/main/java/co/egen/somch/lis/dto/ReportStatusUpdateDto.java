package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.PathologyStatusEnum;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class ReportStatusUpdateDto {
    private String reportNcId;
    private PathologyStatusEnum sampleCollectionStatus;
}