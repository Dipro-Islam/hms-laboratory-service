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
public class EmployeeDepartmentDto {

  private String employeeResourceAccessId;

  private String employeeId;
  private String employeeNcId;
  private String emailPersonal;
  private String contactNumber;
  private String fullName;
  private String firstName;
  private String lastName;
  private String fatherName;
  private String motherName;

  private String departmentId;
  private String departmentName;

  private String resourceWiseAccessEnumKey;
  private String resourceWiseAccessEnumValue;
  private PathologyStatusEnum pathologyStatusEnum;
}
