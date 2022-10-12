package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class RoomProjection {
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

    @QueryProjection
    public RoomProjection(String id, String departmentId, String departmentName, String roomId, String roomName, String roomCapacity, String genderId, String genderName, Boolean isDefault, Boolean enabled) {
        this.id = id;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.roomId = roomId;
        this.roomName = roomName;
        this.roomCapacity = roomCapacity;
        this.genderId = genderId;
        this.genderName = genderName;
        this.isDefault = isDefault;
        this.enabled = enabled;
    }
}
