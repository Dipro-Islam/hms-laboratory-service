package co.egen.somch.lis.dto;

import com.querydsl.core.annotations.QueryProjection;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"barcodeUid"})
public class SampleCollectionBarcodeDto {
    private String id;
    private String barcodeUid;
    private String testShortNameList;
    private String patientId;
    private LocalDateTime dob;
    private String age;
    private String testName;
    private String patientDetailsId;
    private String gender;
    private String specimen;

    @QueryProjection
    public SampleCollectionBarcodeDto(String id, String barcodeUid, String patientId, LocalDateTime dob) {
        this.id = id;
        this.barcodeUid = barcodeUid;
        this.patientId = patientId;
        this.dob = dob;
    }

    @QueryProjection
    public SampleCollectionBarcodeDto(String id, String testName, String patientDetailsId) {
        this.id = id;
        this.testName = testName;
        this.patientDetailsId = patientDetailsId;
    }
}
