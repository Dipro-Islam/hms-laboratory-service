package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestDetailForBillingDto {
    private String id;
    private String testId;
    private String testCode;
    private String itemId;
    private String testName;
    private String departmentType;
    private String departmentId;
    private String departmentName;
    private Double testRate;
    private Integer normalReportHour;
    private Boolean autoApproved;
}
