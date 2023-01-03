package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.RoomSearchDto;
import co.egen.somch.lis.entity.QRoom;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class RoomPredicate {
    private final static QRoom qRoom = QRoom.room;

    public static Predicate searchRoom(GlobalTextSearchDto globalTextSearchDto) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        //todo use containsIgnoreCase instead like
        if (null != globalTextSearchDto.getGlobalText() && StringUtils.isNotBlank(globalTextSearchDto.getGlobalText())) {
            booleanBuilder.or(qRoom.departmentName.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qRoom.roomName.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qRoom.genderName.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qRoom.id.like("%" + globalTextSearchDto.getGlobalText() + "%"));
        }
        return booleanBuilder;
    }

    public static Predicate searchById(String id) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(id)) {
            booleanBuilder.and(qRoom.id.eq(id));
        }
        return booleanBuilder;
    }

    public static Predicate searchRoom(RoomSearchDto roomSearchDto) {
        BooleanBuilder bb = new BooleanBuilder();
        if (StringUtils.isNotEmpty(roomSearchDto.getDepartmentId())) {
            bb.and(qRoom.departmentId.eq(roomSearchDto.getDepartmentId()));
        }
        if (StringUtils.isNotEmpty(roomSearchDto.getGenderId())) {
            bb.and(qRoom.genderId.eq(roomSearchDto.getGenderId()));
        }
        return bb;
    }
}
