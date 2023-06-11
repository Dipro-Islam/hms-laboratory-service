package co.egen.somch.lis.controller;

import co.egen.somch.common.dto.registration_service.LookupEnumDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.service.LaboratoryLookupEnumService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/lookup-enum", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class LaboratoryLookupEnumController {

  private final LaboratoryLookupEnumService laboratoryLookupEnumService;
  private final ApiResponseEntityFactory responseFactory;

  // ###use_pagination
  @GetMapping()
  public ResponseEntity<ApiResponse<List<LookupEnumDto>>> getAll() {
    return responseFactory.getResponse(laboratoryLookupEnumService.getAllLaboratoryLookupEnum());
  }

}
