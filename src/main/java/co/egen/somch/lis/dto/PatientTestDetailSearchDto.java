package co.egen.somch.lis.dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.billing_service.InvoiceCreationSource;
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
  private String reportNcId;
  private String reportGroup;
  private String patientTestDetailId;
  private String departmentId;
  private List<String> departmentIdList;
  private String departmentName;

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

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime fromDateForReportFinalized;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime toDateForReportFinalized;

  private String patientId;
  private String patientNcId;
  private String prescriptionId;
  private String prescriptionNcId;
  private String admissionId;
  private String admissionNcId;
  private String invoiceId;
  private String invoiceNcId;

  private String testItemId;
  private List<String> testItemIdList;
  private String testItemName;

  private String patientTestId;

  private List<String> patientTestIdList;

  private String prescriptionInvestigationId;
  private List<String> prescriptionInvestigationIdList;

  @Enumerated(EnumType.STRING)
  private List<PathologyStatusEnum> pathologyStatusEnumList;

  @Enumerated(EnumType.STRING)
  private PathologyStatusEnum pathologyStatusEnumKey;

  private List<DepartmentTypeEnum> departmentTypeEnumKeyList;

  private List<String> prescriptionIdList;
  private List<String> prescriptionNcIdList;
  private InvoiceCreationSource invoiceCreationSource;
  private List<InvoiceCreationSource> invoiceCreationSourceList;
}
