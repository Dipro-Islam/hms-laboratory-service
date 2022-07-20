package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;


@Data
@NoArgsConstructor
@Accessors(chain = true)
@Entity
@Table(name = "lis_employee_privilege")
public class LisEmployeePrivilege {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "reg_employee_id", nullable = false)
    private String regEmployeeId;

    @Column(name = "verified_ind")
    private Integer verifiedInd;

    @Column(name = "submited_ind")
    private Integer submitedInd;

    @Column(name = "finalized_ind")
    private Integer finalizedInd;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "enabled")
    private Boolean enabled;

    @Column(name = "update_by")
    private String updateBy;

    @Column(name = "update_at")
    private Instant updateAt;


}