package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientTestResultDto {
    private LocalDateTime createdDate; //todo  remove extra field
    private String lastModifiedBy; //todo  remove extra field
    private LocalDateTime lastModifiedDate; //todo remove  extra field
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
    private String analyzerDesc; // todo need to add reportText property
    private String result;
    private String result1;
    private String result2;
    private String result3;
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
    private Integer showInRep; // todo need to add showInd property
    private Integer resultType;
    private Integer machineInt;
    private Integer machineValArrived;
    private Instant macResArrOn;
    private String macResDone;
    private String originalResult;
    private String factorValue;
    private Integer groupSerialNo; // todo change property to: attributeGroupSerialNo
    private String stampId;
    private String analyzerdtlId;
    private Integer repeatRequestInd;
    private Integer repeatDoneInd;
    private Double repeatQty;
    // todo need to add 5 more properties to sync with Entity(patientTestDetailId,normalRange, testItemAttributeId, testItemId, testTemplateId )
}
