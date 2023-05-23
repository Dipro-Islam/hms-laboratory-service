package co.egen.somch.lis.controller;

import co.egen.somch.lis.service.reportPrint.ReportPrintService;
import com.itextpdf.text.DocumentException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping(path = "/report-print", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class ReportPrintController {

  private final ReportPrintService reportPrintService;

  @GetMapping("/print")
  public ResponseEntity<byte[]> printReport(@RequestParam String id, @RequestParam boolean headerFooter, @RequestParam(required = false, defaultValue = "false") boolean isPrintByPatient) throws DocumentException, IOException {
      return reportPrintService.generateReport(id, headerFooter, isPrintByPatient);
  }
}
