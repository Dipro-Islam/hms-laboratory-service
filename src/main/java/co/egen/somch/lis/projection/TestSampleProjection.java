package co.egen.somch.lis.projection;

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

public class TestSampleProjection {
    private String id;

    private String sampleName;

    @QueryProjection
    public TestSampleProjection(String id, String sampleName) {
        this.id = id;
        this.sampleName = sampleName;
    }

    @QueryProjection
    public TestSampleProjection(String sampleName) {
        this.sampleName = sampleName;
    }
}
