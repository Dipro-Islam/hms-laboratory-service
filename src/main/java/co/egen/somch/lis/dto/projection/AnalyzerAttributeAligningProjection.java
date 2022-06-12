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
    private String analyzerAttributeId;
    private String analyzerAttributeCode;
    private String analyzerAttributeName;
    private String testItemId;
    private String testItemCode;
    private String itemName;

    @QueryProjection
    public AnalyzerAttributeAligningProjection(String id, String analyzerName, String analyzerAttributeId, String analyzerAttributeCode, String analyzerAttributeName, String testItemId, String testItemCode, String itemName) {
        this.id = id;
        this.analyzerName = analyzerName;
        this.analyzerAttributeId = analyzerAttributeId;
        this.analyzerAttributeCode = analyzerAttributeCode;
        this.analyzerAttributeName = analyzerAttributeName;
        this.testItemId = testItemId;
        this.testItemCode = testItemCode;
        this.itemName = itemName;
    }

    @QueryProjection
    public AnalyzerAttributeAligningProjection(String analyzerName, String analyzerAttributeId, String analyzerAttributeCode, String analyzerAttributeName, String testItemId, String testItemCode, String itemName) {
        this.analyzerName = analyzerName;
        this.analyzerAttributeId = analyzerAttributeId;
        this.analyzerAttributeCode = analyzerAttributeCode;
        this.analyzerAttributeName = analyzerAttributeName;
        this.testItemId = testItemId;
        this.testItemCode = testItemCode;
        this.itemName = itemName;
    }
}
