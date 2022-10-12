package co.egen.somch.lis.dto.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AnalyzerAttributeProjection {

    private String id;
    private String analyzerAttributeName;

    @QueryProjection
    public AnalyzerAttributeProjection(String id, String analyzerAttributeName) {
        this.id = id;
        this.analyzerAttributeName = analyzerAttributeName;
    }
}
