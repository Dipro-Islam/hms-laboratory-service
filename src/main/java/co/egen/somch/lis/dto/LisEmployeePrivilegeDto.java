package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class LisEmployeePrivilegeDto implements Serializable {
    private String id;
    private String regEmployeeId;
    private Integer verifiedInd;
    private Integer submitedInd;
    private Integer finalizedInd;
    private String createdBy;
    private Instant createdAt;
    private Boolean enabled;
    private String updateBy;
    private Instant updateAt;
}
