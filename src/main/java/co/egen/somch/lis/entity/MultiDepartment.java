package co.egen.somch.lis.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Getter
@Setter
@Data
@Table(name = "lis_multi_department")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
//todo where is the use
public class MultiDepartment extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "master_department_id")
    private String masterDepartmentId;

    @Column(name = "secondary_department_id")
    private String secondary_department_id;

    @Column(name = "signatory_doctor_id")
    private String signatory_doctor_id;

}
