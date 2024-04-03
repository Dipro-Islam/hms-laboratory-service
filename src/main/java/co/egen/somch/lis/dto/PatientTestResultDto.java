package co.egen.somch.lis.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientTestResultDto {

  private String id;
  private String testResult;
  private String pathinvoicedtlId;
  private String invoiceId;
  private String invoicedtlId;
  private String labId;
  private Long itemId;
  private String analyzerId;
  private Long testAttributeId;
  private Integer attributeSerialNo;
  private String attributeName;
  private String machineAttribute;
  private String reportText;
  private String result;
  private String result1;
  private String result2;
  private String result3;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime resultDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime modifiedDate;
  private String comments;
  private String note;
  private String interpretation;
  private String plainText;
  private String unit;
  private String testGroupId;
  private String groupTxt;
  private String referencevalueId;
  private String referencevalue;
  private String testMethod;
  private Boolean showInd;
  private Integer resultType;
  private Integer machineInt;
  private Integer machineValArrived;
  private String originalResult;
  private String factorValue;
  private Integer groupSerialNo;
  private Integer repeatRequestInd;
  private Integer repeatDoneInd;
  private Double repeatQty;
  private PatientTestDetailDto patientTestDetailDto;
  private String patientTestDetailId;
  private String normalRange;
  private String testItemAttributeId;
  private TestItemDto testItemDto;
  private String testItemId;
  private String testTemplateId;
  private LocalDateTime createdDate;
  private String lastModifiedBy;
  private LocalDateTime lastModifiedDate;
}
