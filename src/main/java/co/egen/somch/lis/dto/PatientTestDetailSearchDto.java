package co.egen.somch.lis.dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.registration_service.DepartmentTypeEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientTestDetailSearchDto extends SearchDto {

    private List<ResourceWiseAccessEnum> resourceWiseAccessEnumList;

    private String barcode;
    private String reportUUID;
    private String reportGroup;
    private String patientTestDetailIdList;
    private String departmentId;
    private List<String> departmentIdList;
    private String departmentName;
    @Enumerated(EnumType.STRING)
    private DepartmentTypeEnum departmentTypeEnumKey;

    private String searchTerm;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fromDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime toDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fromDateCollectedAt;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime toDateCollectedAt;

    private String patientId;
    private String patientNcId;
    private String prescriptionId;
    private String prescriptionNcId;
    private String admissionId;
    private String admissionNcId;
    private String invoiceId;
    private String invoiceNcId;

    private String testItemId;
    private String testItemName;

    private String patientTestId;
    private List<PathologyStatusEnum> pathologyStatusEnumList;





    private List<DepartmentTypeEnum> departmentTypeEnumKeyList;

}
