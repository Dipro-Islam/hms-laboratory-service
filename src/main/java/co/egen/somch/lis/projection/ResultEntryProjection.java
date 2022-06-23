package co.egen.somch.lis.projection;


import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class ResultEntryProjection {
    private String id;
    private String patientId;
    private String patientName;
    private String admissionId;
    private String invoiceNo;
    private String testName;
    private String departmentName;
    private String analyzerName;
    private String status;
}
