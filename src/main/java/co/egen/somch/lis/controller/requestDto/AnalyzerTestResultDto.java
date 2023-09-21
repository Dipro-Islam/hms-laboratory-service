package co.egen.somch.lis.controller.requestDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerTestResultDto {
  private String analyzerUid;
  private String barcodeUid;
  private String analyzerAttributeUid;
  private String analyzerAttributeResult;
  private String analyzerAttributeResultUnit;
  private LocalDateTime analyzerAttributeResultAt;

}
