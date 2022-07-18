package co.egen.somch.lis.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class EmployeeDto {
    String employeeName;
    String employeePkId;
}
