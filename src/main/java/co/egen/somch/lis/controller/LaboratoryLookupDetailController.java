package co.egen.somch.lis.controller;

import co.egen.somch.common.dto.registration_service.LookupDetailDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.controller.requestDto.LaboratoryLookupDetailSearchDto;
import co.egen.somch.lis.controller.responseDto.LaboratoryLookupDetailByLookupEnumResponse;
import co.egen.somch.lis.dto.LaboratoryLookupDetailDto;
import co.egen.somch.lis.service.LaboratoryLookupDetailService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class LaboratoryLookupDetailController {

  private final LaboratoryLookupDetailService laboratoryLookupDetailService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<LaboratoryLookupDetailDto>> save(
    @RequestBody LaboratoryLookupDetailDto laboratoryLookupDetailDto) {
    return responseFactory.saveResponse("saved success", laboratoryLookupDetailService.save(laboratoryLookupDetailDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<LookupDetailDto>> update(
    @RequestParam("id") String id, @RequestBody LaboratoryLookupDetailDto laboratoryLookupDetailDto) {
    laboratoryLookupDetailService.update(id, laboratoryLookupDetailDto);
    return responseFactory.updateResponse("Lookup detail updated successfully");
  }
  // ###use_pagination
  @PostMapping("/byEnumKeyList")
  public ResponseEntity<ApiResponse<List<LaboratoryLookupDetailByLookupEnumResponse<LaboratoryLookupDetailDto>>>>
  searchLookupDetailByEnumKeyList(@RequestBody LaboratoryLookupDetailSearchDto laboratoryLookupDetailSearchDto) {
      return responseFactory.getResponse(
        laboratoryLookupDetailService.searchLaboratoryLookupDetailListByEnumKey(laboratoryLookupDetailSearchDto));
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<LaboratoryLookupDetailDto>>> searchLookupDetailPage(
    @RequestBody LaboratoryLookupDetailSearchDto laboratoryLookupDetailSearchDto) {
    if (Objects.nonNull(laboratoryLookupDetailSearchDto.getPage())) {
      return responseFactory.getResponse(
        laboratoryLookupDetailService.searchLaboratoryLookupDetail(laboratoryLookupDetailSearchDto));
    }
    throw new UserInformException("no page nubmer");
  }

}
