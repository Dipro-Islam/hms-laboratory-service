package co.egen.somch.lis.entity;

import co.egen.somch.common.enums.registration_service.StatusEnum;
import co.egen.somch.lis.enums.LaboratoryLookupEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import javax.persistence.*;


@Entity
@Table(name = "lis_laboratory_lookup_detail")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class LaboratoryLookupDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @Column(name = "serial_no")
  private Integer serialNo;

  @Column(name = "laboratory_lookup_enum_key")
  @Enumerated(EnumType.STRING)
  private LaboratoryLookupEnum laboratoryLookupEnumKey;

  @Column(name = "laboratory_lookup_enum_value")
  private String laboratoryLookupEnumValue;

  @Column(name = "status_enum_key")
  @Enumerated(EnumType.STRING)
  private StatusEnum statusEnumKey;

  @Column(name = "status_enum_value")
  private String statusEnumValue;

  public LaboratoryLookupDetail(String id) {
    this.id = id;
  }
}
