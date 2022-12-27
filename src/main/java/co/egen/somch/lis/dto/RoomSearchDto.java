package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.Data;

@Data
public class RoomSearchDto extends SearchDto {

    private String departmentId;
    private String genderId;
    private String globalSearch;
}
