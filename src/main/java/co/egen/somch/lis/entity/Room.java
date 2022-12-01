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
import javax.persistence.UniqueConstraint;

@Entity
@Data
@NoArgsConstructor
@Accessors(chain = true)
@Table(name = "lis_room",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_room_room_name_room_id",
                        columnNames = {"room_name", "room_id"})
        })
public class Room extends Auditable {

  @Column(name = "is_default")
  protected Boolean isDefault = false;
  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;
  @Column(name = "department_id")
  private String departmentId;
  @Column(name = "department_name")
  private String departmentName;
  @Column(name = "room_id")
  private String roomId;
  @Column(name = "room_name")
  private String roomName;
  @Column(name = "room_capacity")
  private String roomCapacity;
  @Column(name = "gender_id")
  private String genderId;
  @Column(name = "gender_name")
  private String genderName;

}
