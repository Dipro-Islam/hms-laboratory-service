package co.egen.somch.lis.controller.requestDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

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
  private String analyzerAttributeName;
  private String analyzerAttributeResult;
  private String analyzerAttributeResultUnit;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime analyzerAttributeResultAt;

}
