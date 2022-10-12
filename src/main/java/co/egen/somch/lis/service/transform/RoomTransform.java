package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.RoomDto;
import co.egen.somch.lis.entity.Room;
import org.apache.commons.lang3.ObjectUtils;

public class RoomTransform {

    public static Room toRoom(RoomDto roomDto) {
        return new Room().setId(roomDto.getId())
                .setDepartmentId(roomDto.getDepartmentId())
                .setDepartmentName(roomDto.getDepartmentName())
                .setRoomId(roomDto.getRoomId())
                .setRoomName(roomDto.getRoomName())
                .setRoomCapacity(roomDto.getRoomCapacity())
                .setGenderId(roomDto.getGenderId())
                .setGenderName(roomDto.getGenderName())
                .setIsDefault(ObjectUtils.isNotEmpty(roomDto.getIsDefault()) ? roomDto.getIsDefault() : false);
    }

    public static RoomDto toRoomDto(Room room) {
        return new RoomDto().setId(room.getId())
                .setDepartmentId(room.getDepartmentId())
                .setDepartmentName(room.getDepartmentName())
                .setRoomId(room.getRoomId())
                .setRoomName(room.getRoomName())
                .setRoomCapacity(room.getRoomCapacity())
                .setGenderId(room.getGenderId())
                .setGenderName(room.getGenderName())
                .setIsDefault(room.getIsDefault())
                .setEnabled(room.getEnabled());
    }
}
