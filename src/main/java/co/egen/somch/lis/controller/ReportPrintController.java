package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.service.reportPrint.ReportPrintService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/report-print", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class ReportPrintController {

  private final ReportPrintService reportPrintService;

  @GetMapping("/print")
  public ResponseEntity<byte[]> printReport(@RequestParam String id, @RequestParam boolean headerFooter) {
    try {
      return reportPrintService.generateReport(id, headerFooter);
    } catch (Exception e) {
      log.error("Error in printing report {}", e.getMessage());
      return null;
    }
  }
}
