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

public class TestSampleContainerProjection {
    private String id;
    private String sampleContainerName;

    @QueryProjection
    public TestSampleContainerProjection(String id, String sampleContainerName) {
        this.id = id;
        this.sampleContainerName = sampleContainerName;
    }

    @QueryProjection
    public TestSampleContainerProjection(String sampleContainerName) {
        this.sampleContainerName = sampleContainerName;
    }
}
