package co.egen.somch.lis.service.reportPrint;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.lis.dto.ReportDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.projection.QReportProjection;
import co.egen.somch.lis.projection.ReportProjection;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.utils.Utils;
import com.itextpdf.text.DocumentException;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.w3c.tidy.Tidy;
import org.xhtmlrenderer.pdf.ITextRenderer;

import javax.persistence.EntityManager;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.time.LocalDateTime;
import java.util.function.Function;

import static com.itextpdf.text.pdf.BaseFont.EMBEDDED;
import static com.itextpdf.text.pdf.BaseFont.IDENTITY_H;


@Service
@Slf4j
@RequiredArgsConstructor
@org.springframework.transaction.annotation.Transactional
public class ReportPrintService {

  private final RegistrationSupport registrationSupport;
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final TemplateEngine templateEngine;
  private final PatientTestDetailRepository patientTestDetailRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private Function<String, InputStream> functionInputStream = this.getClass()::getResourceAsStream;
  private static final String UTF_8 = "UTF-8";

  public ResponseEntity<byte[]> generateReport(String id, boolean headerFooter, boolean isPrintByPatient) throws DocumentException, IOException {

    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    final QPatientTest qPatientTest = QPatientTest.patientTest;
    final QTestItem qTestItem = QTestItem.testItem;

    final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
    query.from(qPatientTestDetail)
      .leftJoin(qPatientTestDetail.patientTest, qPatientTest)
      .leftJoin(qPatientTestDetail.testItem, qTestItem)
      .where(qPatientTestDetail.id.eq(id));

    ReportProjection reportProjection = query.select(new QReportProjection(
        qPatientTest.prescriptionNcId,
        qPatientTest.admissionNcId,
        qPatientTest.invoiceNcId,
        qPatientTestDetail.reportNcId,
        qPatientTest.patientNcId,
        qPatientTest.patientName,
        qPatientTest.genderName,
        qTestItem.name,
        qTestItem.name,
        qPatientTestDetail.reportText,
        qPatientTestDetail.preparedBy,
        qPatientTestDetail.verifiedBy,
        qPatientTestDetail.finalizedBy,
        qPatientTestDetail.preparedByName,
        qPatientTestDetail.receivedAt,
        qPatientTest.dob,
        qPatientTestDetail.finalizedAt))
      .fetchFirst();

    ReportDto reportDto = new ReportDto();
    reportDto
            .setHospitalLogo(Utils.getResouceAsBase64String(functionInputStream.apply("/reports/images/somch_logo.png")))
      .setHospitalName("Sylhet MAG Osmani Medical College")
      .setHospitalAddress("Medical College Rd, Sylhet")
      .setReportTitle(reportProjection.getReportTitle())
      .setPrescriptionNcId(reportProjection.getPrescriptionNcId())
      .setAdmissionNcId(reportProjection.getAdmissionNcId())
      .setPatientBed(reportProjection.getPatientBed())
      .setInvoiceNcId(reportProjection.getInvoiceNcId())
      .setReportNcId(reportProjection.getReportNcId())
      .setPatientNcId(reportProjection.getPatientNcId())
      .setPatientName(reportProjection.getPatientName())
      .setGenderName(reportProjection.getGenderName())
      .setAge(reportProjection.getAge())
      .setTestName(reportProjection.getItemName())
      .setReportText(reportProjection.getReportText())
      .setPreparedByName(reportProjection.getPreparedBy() != null ? registrationSupport.getEmployeeName(reportProjection.getPreparedBy()) : "")
      .setVerifiedByName(reportProjection.getVerifiedBy() != null ? registrationSupport.getEmployeeName(reportProjection.getVerifiedBy()) : "")
      .setFinalizedByName(reportProjection.getFinalizedBy() != null ? registrationSupport.getEmployeeName(reportProjection.getFinalizedBy()) : "")
      .setRefDoctor(reportProjection.getDoctorName())
      .setIncludeHeaderFooter(headerFooter);

    Context context = new Context();
    context.setVariable("data", reportDto);
    String image = "data:image/*;base64," + reportDto.getHospitalLogo();
    context.setVariable("image", image);

    ITextRenderer renderer = new ITextRenderer();
    renderer.getSharedContext()
      .setReplacedElementFactory(new BarcodeReplacedElementFactory(renderer.getOutputDevice()));

    renderer.getFontResolver().addFont("templates/Code39.ttf", IDENTITY_H, EMBEDDED);
    renderer.getFontResolver().addFont("templates/Segoe UI.ttf", IDENTITY_H, EMBEDDED);

    String baseUrl = FileSystems.getDefault().getPath("src", "main", "resources", "templates").toUri().toURL().toString();

    String renderedHtmlContent = templateEngine.process("nonLabTemplate_", context);
    String xHtml = convertToXhtml(renderedHtmlContent);

    renderer.setDocumentFromString(xHtml, baseUrl);
    renderer.layout();

    final ByteArrayOutputStream os = new ByteArrayOutputStream();
    renderer.createPDF(os);

    PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(id).orElseThrow(
            () -> new UserInformException("Patient test detail couldn't found " + id));
    if(!isPrintByPatient) {
      patientTestDetail.setPrintedAt(LocalDateTime.now());
      patientTestDetail.setPrintedBy(currentEmployeeProvider.getCurrentEmployee().getId());
      patientTestDetail.setPrintedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());

      if (patientTestDetail.getPrintedCount() == null) {
        patientTestDetail.setPrintedCount(1);
      } else {
        patientTestDetail.setPrintedCount(patientTestDetail.getPrintedCount() + 1);
      }
    }

    patientTestDetailRepository.save(patientTestDetail);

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
