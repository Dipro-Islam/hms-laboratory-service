package co.egen.somch.lis.request_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.MappedSuperclass;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchDto {
    private String searchTerm;
    private Integer page = 0;
    private Integer size = 10;
    private Integer offset = 0;
}
