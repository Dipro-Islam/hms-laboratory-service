package co.egen.somch.lis.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class    PatientTestResultProjectionTwo {
    private String name;
    private String age;
    private LocalDateTime dob;
    private String sex;
    private String registration;
    private String wardOpd;
    private String unit;
    private String bed;
    private String clinicalDx;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime date;
    private String invReg;
    private String sigOfDod;
    private String testItemName;
    private String result;
    private String result1;
    private String result2;
    private String measurementUnit;
    private String normalRange;
    private String attributeName;
    private String attributeGroupName;
    private Integer attributeGroupSerialNo;
    private String testMethod;
    private String departmentName;
    private String testSampleName;
    private String testItemId;
    private String finalizedById;
    private String verifiedById;
    private String preparedById;
    private String doctorName;
    private String patientTestDetailsId;
    private Integer printCount;
    private String wardId;
    private String wardName;
    private String bedId;
    private String bedName;
    private String admissionNcId;

    @QueryProjection
    public PatientTestResultProjectionTwo(String testItemName, String result, String result1, String result2, String measurementUnit, String normalRange, String attributeName, String attributeGroupName, Integer attributeGroupSerialNo, String testMethod, String departmentName, String testSampleName, String testItemId, String finalizedById, String verifiedById, String preparedById, String doctorName, String patientTestDetailsId, Integer printCount, String wardId, String wardName, String bedId, String bedName, String admissionNcId) {
        this.testItemName = testItemName;
        this.result = result;
        this.result1 = result1;
        this.result2 = result2;
        this.measurementUnit = measurementUnit;
        this.normalRange = normalRange;
        this.attributeName = attributeName;
        this.attributeGroupName = attributeGroupName;
        this.attributeGroupSerialNo = attributeGroupSerialNo;
        this.testMethod=testMethod;
        this.departmentName = departmentName;
        this.testSampleName = testSampleName;
        this.testItemId = testItemId;
        this.finalizedById = finalizedById;
        this.verifiedById = verifiedById;
        this.preparedById = preparedById;
        this.doctorName = doctorName;
        this.printCount = printCount;
        this.patientTestDetailsId = patientTestDetailsId;
        this.wardId = wardId;
        this.wardName = wardName;
        this.bedId = bedId;
        this.bedName = bedName;
        this.admissionNcId = admissionNcId;
    }

    @QueryProjection
    public PatientTestResultProjectionTwo(String name, LocalDateTime dob, String sex, String registration, String wardOpd, String unit, String bed, String clinicalDx, LocalDateTime date, String invReg, String sigOfDod, String testItemName, String result, String measurementUnit, String normalRange, String attributeName, String attributeGroupName, String departmentName) {
        this.name = name;
        this.dob = dob;
        this.sex = sex;
        this.registration = registration;
        this.wardOpd = wardOpd;
        this.unit = unit;
        this.bed = bed;
        this.clinicalDx = clinicalDx;
        this.date = date;
        this.invReg = invReg;
        this.sigOfDod = sigOfDod;
        this.testItemName = testItemName;
        this.result = result;
        this.measurementUnit = measurementUnit;
        this.normalRange = normalRange;
        this.attributeName = attributeName;
        this.attributeGroupName = attributeGroupName;
        this.departmentName = departmentName;
    }

    @QueryProjection
    public PatientTestResultProjectionTwo(String name) {
        this.name = name;
    }

    @QueryProjection
    public PatientTestResultProjectionTwo(String testItemName, String result, String measurementUnit, String normalRange, String attributeName, String attributeGroupName, Integer attributeGroupSerialNo, String departmentName, String testSampleName, String testItemId) {
        this.testItemName = testItemName;
        this.result = result;
        this.measurementUnit = measurementUnit;
        this.normalRange = normalRange;
        this.attributeName = attributeName;
        this.attributeGroupName = attributeGroupName;
        this.attributeGroupSerialNo = attributeGroupSerialNo;
        this.departmentName = departmentName;
        this.testSampleName = testSampleName;
        this.testItemId = testItemId;
    }
}
