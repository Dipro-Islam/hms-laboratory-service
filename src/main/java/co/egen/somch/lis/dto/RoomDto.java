package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class RoomDto {

  protected Boolean isDefault;
  protected Boolean enabled = true;
  private String id;
  private String departmentId;
  private String departmentName;
  private String roomId;
  private String roomName;
  private String roomCapacity;
  private String genderId;
  private String genderName;
}
