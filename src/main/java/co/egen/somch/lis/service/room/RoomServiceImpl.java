package co.egen.somch.lis.service.room;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.RoomDto;
import co.egen.somch.lis.dto.RoomSearchDto;
import co.egen.somch.lis.entity.QRoom;
import co.egen.somch.lis.entity.Room;
import co.egen.somch.lis.projection.QRoomProjection;
import co.egen.somch.lis.projection.RoomProjection;
import co.egen.somch.lis.repository.RoomRepository;
import co.egen.somch.lis.service.predicate.RoomPredicate;
import co.egen.somch.lis.service.transform.RoomTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
@org.springframework.transaction.annotation.Transactional
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final EntityManager entityManager;

    @Override
    public RoomDto saveRoomDto(RoomDto roomDto) {
        return RoomTransform
                .toRoomDto(roomRepository.save(RoomTransform.toRoom(roomDto)));
    }

    @Override
    public RoomDto updateRoomDto(RoomDto roomDto) {
        return RoomTransform
                .toRoomDto(roomRepository.save(RoomTransform.toRoom(roomDto)));
    }

    @Override
    public void deleteRoomDto(String id) {
        roomRepository.deleteById(id);
    }

    @Override
    public Page<RoomProjection> getAllRoomDto(GlobalTextSearchDto globalTextSearchDto, Pageable pageable) {
        Predicate predicate = RoomPredicate.searchRoom(globalTextSearchDto);
        final QRoom qRoom = QRoom.room;
        final JPAQuery<Room> roomJPAQuery = new JPAQuery<>(entityManager);
        roomJPAQuery.from(qRoom)
                .where(predicate).orderBy(qRoom.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<RoomProjection> roomProjectionList = roomJPAQuery.select(new QRoomProjection(
                qRoom.id,
                qRoom.departmentId,
                qRoom.departmentName,
                qRoom.roomId,
                qRoom.roomName,
                qRoom.roomCapacity,
                qRoom.genderId,
                qRoom.genderName,
                qRoom.isDefault,
                qRoom.enabled
        )).fetch();
        return new PageImpl<>(roomProjectionList, pageable, roomJPAQuery.stream().count());
    }

    @Override
    public RoomProjection getRoomDto(String id) {
        Predicate predicate = RoomPredicate.searchById(id);
        final QRoom qRoom = QRoom.room;
        final JPAQuery<Room> roomJPAQuery = new JPAQuery<>(entityManager);
        roomJPAQuery.from(qRoom)
                .where(predicate).orderBy(qRoom.createdDate.desc());
        return roomJPAQuery.select(new QRoomProjection(
                qRoom.id,
                qRoom.departmentId,
                qRoom.departmentName,
                qRoom.roomId,
                qRoom.roomName,
                qRoom.roomCapacity,
                qRoom.genderId,
                qRoom.genderName,
                qRoom.isDefault,
                qRoom.enabled
        )).fetchOne();
    }

    @Override
    public Page<RoomProjection> getRoomPage(RoomSearchDto roomSearchDto) {
        QRoom qRoom = QRoom.room;
        Predicate predicate = RoomPredicate.searchRoom(roomSearchDto);
        final JPAQuery<Room> roomJPAQuery = new JPAQuery<>(entityManager);
        Pageable pageable = PageRequest.of(roomSearchDto.getPage(), roomSearchDto.getSize());
        log.debug(String.valueOf(pageable.getPageSize()));
        log.debug(String.valueOf(pageable.getOffset()));
        roomJPAQuery.from(qRoom)
                .where(predicate)
                .orderBy(qRoom.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<RoomProjection> roomProjectionList = roomJPAQuery.select(new QRoomProjection(
                qRoom.id,
                qRoom.departmentId,
                qRoom.departmentName,
                qRoom.roomId,
                qRoom.roomName,
                qRoom.roomCapacity,
                qRoom.genderId,
                qRoom.genderName,
                qRoom.isDefault,
                qRoom.enabled
        )).fetch();
        return new PageImpl<>(roomProjectionList, pageable, roomJPAQuery.fetchCount());
    }

    @Override
    public boolean isAlreadyRoomExistByName(String name) {
        if(roomRepository.findByRoomName(name).isPresent()) {
            return true;
        }
        return false;
    }

}
