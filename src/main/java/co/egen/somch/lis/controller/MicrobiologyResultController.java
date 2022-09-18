package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.MicrobiologyReportProjection;
import co.egen.somch.lis.service.MicrobiologyResult.MicrobiologyResultService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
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
@RequestMapping(path = "/microbiology-result", produces = {"application/json"})
public class MicrobiologyResultController {
    private final MicrobiologyResultService microbiologyResultService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<MicrobiologyResultDto>> saveMicrobiologyResult(@RequestBody MicrobiologyResultDto microbiologyResultDto) {
        log.info("req for saveMicrobiologyResult {}", microbiologyResultDto.toString());
        MicrobiologyResultDto microbiologyResultDto1 = microbiologyResultService.saveMicrobiologyResult(microbiologyResultDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), microbiologyResultDto1);
    }

    @PutMapping()
    ResponseEntity<ApiResponse<MicrobiologyResultDto>> updateMicrobiologyMiscSetup(@RequestBody MicrobiologyResultDto microbiologyResultDto) {
        log.info("req for updateMicrobiologyMiscSetup  {} : ", microbiologyResultDto.toString());
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(), microbiologyResultService.updateMicrobiologyResult(microbiologyResultDto));
    }

    @GetMapping("/by-patient-test-detail/{id}")
    ResponseEntity<ApiResponse<MicrobiologyReportProjection>> getMicrobiologyResultByPatientTestDetail(@PathVariable String id) {
        log.info("req get getMicrobiologyResultByPatientTestDetail by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(microbiologyResultService.getMicrobiologyResultByPatientTestDetailId(id));
    }


}
