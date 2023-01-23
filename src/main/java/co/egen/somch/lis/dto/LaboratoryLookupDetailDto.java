package co.egen.somch.lis.dto;

import co.egen.somch.common.enums.registration_service.StatusEnum;
import co.egen.somch.lis.entity.Auditable;
import co.egen.somch.lis.enums.LaboratoryLookupEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;



@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class LaboratoryLookupDetailDto {


  private String id;

  private String name;

  private String description;

  private Integer serialNo;

  @Enumerated(EnumType.STRING)
  private LaboratoryLookupEnum laboratoryLookupEnumKey;

  private String laboratoryLookupEnumValue;

  @Enumerated(EnumType.STRING)
  private StatusEnum statusEnumKey;

  private String statusEnumValue;

  private Boolean enabled;

  public LaboratoryLookupDetailDto(String id) {
    this.id = id;
  }
}
