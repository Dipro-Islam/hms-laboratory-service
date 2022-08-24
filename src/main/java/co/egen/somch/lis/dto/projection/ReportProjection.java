package co.egen.somch.lis.dto.projection;

import co.egen.somch.common.utill.AgeUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Data
@Accessors(chain = true)
@NoArgsConstructor
public class ReportProjection {
    private String prescriptionNcId;
    private String admissionNcId;
    private String patientBed;
    private String invoiceNcId;
    private String reportNcId;
    private String patientNcId;
    private String patientName;
    private String genderName;
    private String itemName;
    private String reportTitle;
    private String reportText;
    private String preparedBy;
    private String verifiedBy;
    private String finalizedBy;
    private String doctorName;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date appointedAt;

    private String age;

    @QueryProjection
    public ReportProjection(String prescriptionNcId, String admissionNcId, String invoiceNcId, String reportNcId, String patientNcId, String patientName,
                            String genderName, String itemName, String reportTitle, String reportText,
                            String preparedBy, String verifiedBy, String finalizedBy, String doctorName, LocalDateTime appointedAt,
                            LocalDate dob, LocalDateTime finalizeDate) {
        this.prescriptionNcId = prescriptionNcId;
        this.admissionNcId = admissionNcId;
        this.invoiceNcId = invoiceNcId;
        this.reportNcId = reportNcId;
        this.patientNcId = patientNcId;
        this.patientName = patientName;
        this.genderName = genderName;
        this.itemName = itemName;
        this.reportTitle=reportTitle;
        this.reportText = reportText;
        this.preparedBy = preparedBy;
        this.verifiedBy = verifiedBy;
        this.finalizedBy=finalizedBy;
        this.doctorName=doctorName;
        this.appointedAt = Date.from(appointedAt.toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant());
        this.age= AgeUtil.getAge(dob, finalizeDate.toLocalDate(), AgeUtil.AGE_SHORT_FORMATTER);
    }
}
