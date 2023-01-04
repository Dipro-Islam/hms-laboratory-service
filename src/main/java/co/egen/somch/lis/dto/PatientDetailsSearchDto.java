package co.egen.somch.lis.dto;

import co.egen.somch.common.enums.registration_service.DepartmentTypeEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientDetailsSearchDto {
    private String patientId;
    private String prescriptionId;
    private String admissionId;
    private String departmentName;
    private String invoiceNo;
    private List<PathologyStatusEnum> pathologyStatusEnumList;
    private String fromDate;
    private String toDate;
    private Integer page;
    private Integer size = 10;
    private DepartmentTypeEnum departmentTypeEnumKey;
    private List<DepartmentTypeEnum> departmentTypeEnumKeyList;

    private List<String> departmentList;

    private List<ResourceWiseAccessEnum> resourceWiseAccessEnumList;
}
