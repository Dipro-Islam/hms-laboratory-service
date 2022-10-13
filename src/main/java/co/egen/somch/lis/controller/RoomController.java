package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.RoomDto;
import co.egen.somch.lis.dto.RoomSearchDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.RoomProjection;
import co.egen.somch.lis.service.room.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/room", produces = {"application/json"})
public class RoomController {
    private final RoomService roomService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<RoomDto>> saveTestSampleSetup(@RequestBody RoomDto roomDto) {
        log.info("req for save room {}", roomDto.toString());
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), roomService.saveRoomDto(roomDto));
    }

    @PutMapping()
    ResponseEntity<ApiResponse<RoomDto>> updateTestSampleSetup(@RequestBody RoomDto roomDto) {
        log.info("req for save room {} : ", roomDto.toString());
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(), roomService.updateRoomDto(roomDto));
    }

    @GetMapping("/{id}")
    ResponseEntity<ApiResponse<RoomProjection>> getTestSampleSetup(@PathVariable String id) {
        log.info("req get sample by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(roomService.getRoomDto(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<RoomProjection>>> getAllTestSampleSetup(@RequestBody GlobalTextSearchDto globalTextSearchDto, Pageable pageable) {
        log.info("req to get all room by pageable data");
        return apiResponseEntityFactory.getResponse(roomService.getAllRoomDto(globalTextSearchDto, pageable));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<ApiResponse<Object>> deleteTestSampleSetup(@PathVariable String id) {
        log.info("req to delete id : {} : ", id);
        roomService.deleteRoomDto(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @PostMapping("/page")
    public ResponseEntity<ApiResponse<Page<RoomProjection>>> getPathologyRoomPage(
            @RequestBody RoomSearchDto roomSearchDto) {
        try {
            return apiResponseEntityFactory.getResponse(roomService.getRoomPage(roomSearchDto));
        } catch (Exception e) {
            log.error("Error", e);
            return apiResponseEntityFactory.errorResponse("Error");
        }
    }
}
