package co.egen.somch.lis.service.reportPrint;

import co.egen.somch.lis.dto.ReportDto;
import co.egen.somch.lis.dto.projection.QReportProjection;
import co.egen.somch.lis.dto.projection.ReportProjection;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.utils.Utils;
import com.itextpdf.text.DocumentException;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.time.LocalDateTime;

import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.w3c.tidy.Tidy;
import org.xhtmlrenderer.pdf.ITextRenderer;

import javax.persistence.EntityManager;

import static com.itextpdf.text.pdf.BaseFont.EMBEDDED;
import static com.itextpdf.text.pdf.BaseFont.IDENTITY_H;


@Service
@Slf4j
@RequiredArgsConstructor
public class ReportPrintService {

    private final RegistrationSupport registrationSupport;
    private final EntityValidationService entityValidationService;
    private final EntityManager entityManager;
    private final TemplateEngine templateEngine;
    private static final String UTF_8 = "UTF-8";

    @Transactional
    public ResponseEntity<byte[]> generateRadiologyReport(String id) throws DocumentException, IOException {

        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QPatientTestDetail patientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestItem testItem = QTestItem.testItem;

        final JPAQuery<ReportProjection> query = new JPAQuery<>(entityManager);
        var detail = query.from(qPatientTest)
                .leftJoin(qPatientTest.patientTestDetailList, patientTestDetail)
                .leftJoin(patientTestDetail.testItem, testItem)
                .where(patientTestDetail.id.eq(id))
                .select(new QReportProjection(patientTestDetail.prescriptionNcId,qPatientTest.admissionNcId,qPatientTest.invoiceNcId,patientTestDetail.reportUUID, qPatientTest.patientNcId,
                        qPatientTest.patientName, qPatientTest.genderName,
                        testItem.itemName,testItem.itemName, patientTestDetail.reportText, patientTestDetail.preparedBy,
                        patientTestDetail.verifiedBy,patientTestDetail.finalizedBy,patientTestDetail.doctorName, patientTestDetail.receivedAt, qPatientTest.dob, patientTestDetail.finalizedAt))
                .fetchFirst();

        ReportDto reportDto=new ReportDto();
        reportDto
                .setHospitalLogo(Utils.getResouceAsBase64String("/reports/images/somch_logo.png"))
                .setHospitalName("Sylhet MAG Osmani Medical College")
                .setHospitalAddress("Medical College Rd, Sylhet")
                .setReportTitle(detail.getReportTitle())
                .setPrescriptionNcId(detail.getPrescriptionNcId())
                .setAdmissionNcId(detail.getAdmissionNcId())
                .setPatientBed(detail.getPatientBed())
                .setInvoiceNcId(detail.getInvoiceNcId())
                .setReportNcId(detail.getReportNcId())
                .setPatientNcId(detail.getPatientNcId())
                .setPatientName(detail.getPatientName())
                .setGenderName(detail.getGenderName())
                .setAge(detail.getAge())
                .setTestName(detail.getItemName())
                .setReportText(detail.getReportText())
                .setPreparedByName(registrationSupport.getEmployeeName(detail.getPreparedBy()))
                .setVerifiedByName(registrationSupport.getEmployeeName(detail.getVerifiedBy()))
                .setFinalizedByName(registrationSupport.getEmployeeName(detail.getFinalizedBy()))
                .setRefDoctor(detail.getDoctorName());


        Context context = new Context();
        context.setVariable("data", reportDto);
        String image = "data:image/*;base64," + reportDto.getHospitalLogo();
        context.setVariable("image",  image);

        String renderedHtmlContent = templateEngine.process("nonLabTemplate_", context);
        String xHtml = convertToXhtml(renderedHtmlContent);

        ITextRenderer renderer = new ITextRenderer();
        renderer.getSharedContext()
                .setReplacedElementFactory(new BarcodeReplacedElementFactory(renderer.getOutputDevice()));

        renderer.getFontResolver().addFont("report-templates/Code39.ttf", IDENTITY_H, EMBEDDED);
        renderer.getFontResolver().addFont("report-templates/Segoe UI.ttf", IDENTITY_H, EMBEDDED);

        String baseUrl = FileSystems.getDefault().getPath("src", "main", "resources", "report-templates").toUri().toURL().toString();
        renderer.setDocumentFromString(xHtml, baseUrl);
        renderer.layout();

        final ByteArrayOutputStream os = new ByteArrayOutputStream();
        renderer.createPDF(os);

        return ResponseEntity.ok().body(os.toByteArray());
    }

    private String convertToXhtml(String html) {
        Tidy tidy = new Tidy();
        tidy.setInputEncoding(UTF_8);
        tidy.setOutputEncoding(UTF_8);
        tidy.setXHTML(true);
        ByteArrayInputStream inputStream = new ByteArrayInputStream(html.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        tidy.parseDOM(inputStream, outputStream);
        return outputStream.toString(StandardCharsets.UTF_8);
    }
}
