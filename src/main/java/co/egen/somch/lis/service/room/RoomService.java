package co.egen.somch.lis.service.room;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.RoomDto;
import co.egen.somch.lis.dto.RoomSearchDto;
import co.egen.somch.lis.projection.RoomProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RoomService {
    RoomDto saveRoomDto(RoomDto roomDto);

    RoomDto updateRoomDto(RoomDto roomDto);

    void deleteRoomDto(String id);

    Page<RoomProjection> getAllRoomDto(GlobalTextSearchDto globalTextSearchDto, Pageable pageable);

    RoomProjection getRoomDto(String id);

    Page<RoomProjection> getRoomPage(RoomSearchDto roomSearchDto);

    boolean isAlreadyRoomExistByName(String name);
}
