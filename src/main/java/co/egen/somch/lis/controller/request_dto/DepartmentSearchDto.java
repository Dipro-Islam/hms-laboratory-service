package co.egen.somch.lis.controller.request_dto;


import lombok.Data;

@Data
public class DepartmentSearchDto {
	
	private String searchTerm;
	private Integer page;
	private Integer size = 10;
}
