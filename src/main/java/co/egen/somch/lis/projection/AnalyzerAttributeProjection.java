package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AnalyzerAttributeProjection {

    private String id;
    private String analyzerAttributeId;
    private String analyzerAttributeName;

    @QueryProjection
    public AnalyzerAttributeProjection(String id, String AnalyzerAttributeId, String analyzerAttributeName) {
        this.id = id;
        this.analyzerAttributeId = AnalyzerAttributeId;
        this.analyzerAttributeName = analyzerAttributeName;
    }
}
