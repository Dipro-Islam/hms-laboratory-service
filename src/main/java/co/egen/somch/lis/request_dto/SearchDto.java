package co.egen.somch.lis.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SearchDto {

    private String searchTerm;
    private Integer page = 0;
    private Integer size = 10;
}
