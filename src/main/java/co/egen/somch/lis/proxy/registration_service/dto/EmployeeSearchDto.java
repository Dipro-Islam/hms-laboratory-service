package co.egen.somch.lis.proxy.registration_service.dto;

import lombok.Data;

import java.util.List;


@Data
public class EmployeeSearchDto {

    private String employeeTypeEnumKey;
    private String employeeId;
    private String name;
    private String contactNumber;
    private List<String> employeeIdList;
    private String searchTerm;
    private Integer page;
    private Integer size = 10;
}
