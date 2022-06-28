package co.egen.somch.lis.request_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchDto {
    private String searchTerm;
    private Integer page = 0;
    private Integer size = 10;
    private Integer offset = 0;
}
