package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class AnalyzerTestOrderProjection {

  private String barcodeUid;
  private String analyzerAttributeUid;
  private String analyzerAttributeResult;

  @QueryProjection
  public AnalyzerTestOrderProjection(String barcodeUid, String analyzerAttributeUid, String analyzerAttributeResult) {
    this.barcodeUid = barcodeUid;
    this.analyzerAttributeUid = analyzerAttributeUid;
    this.analyzerAttributeResult = analyzerAttributeResult;
  }
}
