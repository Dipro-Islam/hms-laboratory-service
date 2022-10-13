package co.egen.somch.lis.dto.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class AnalyzerAttributeAligningProjection {

    private String id;
    private String analyzerName;
    private String analyzerId;
    private String analyzerAttributeId;
    private String analyzerAttributeCode;
    private String analyzerAttributeName;
    private String testItemId;
    private String testItemCode;
    private String itemName;
    private String testItemAttributeId;
    private String testItemAttributeName;

    @QueryProjection
    public AnalyzerAttributeAligningProjection(String id, String analyzerName, String analyzerId, String analyzerAttributeId, String analyzerAttributeCode, String analyzerAttributeName, String testItemId, String testItemCode, String itemName, String testItemAttributeId, String testItemAttributeName) {
        this.id = id;
        this.analyzerName = analyzerName;
        this.analyzerId = analyzerId;
        this.analyzerAttributeId = analyzerAttributeId;
        this.analyzerAttributeCode = analyzerAttributeCode;
        this.analyzerAttributeName = analyzerAttributeName;
        this.testItemId = testItemId;
        this.testItemCode = testItemCode;
        this.itemName = itemName;
        this.testItemAttributeId = testItemAttributeId;
        this.testItemAttributeName = testItemAttributeName;
    }
}
