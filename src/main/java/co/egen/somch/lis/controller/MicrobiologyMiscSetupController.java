package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.enums.MBMiscIndicator;
import co.egen.somch.lis.enums.MBMiscKey;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.MicrobiologyMiscSetup.MicrobiologyMiscSetupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/microbiology-misc-setup")
public class MicrobiologyMiscSetupController {

    private final MicrobiologyMiscSetupService microbiologyMiscSetupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<MicrobiologyMiscSetupDto>> saveMicrobiologyMiscSetup(
            @RequestBody MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        log.info("req for MicrobiologyMiscSetup {}", microbiologyMiscSetupDto.toString());
        return apiResponseEntityFactory.saveResponse(
                StatusEnum.SAVE_SUCCESSFULLY.getValue(), microbiologyMiscSetupService.saveMicrobiologyMiscSetup(microbiologyMiscSetupDto));
    }

    @PutMapping()
    ResponseEntity<ApiResponse<MicrobiologyMiscSetupDto>> updateMicrobiologyMiscSetup(
            @RequestBody MicrobiologyMiscSetupDto testSampleSetupDto) {
        log.info("req for MicrobiologyMiscSetup {} : ", testSampleSetupDto.toString());
        return apiResponseEntityFactory.updateResponse(
                StatusEnum.UPDATE_SUCCESSFULLY.getValue(), microbiologyMiscSetupService.updateMicrobiologyMiscSetup(testSampleSetupDto));
    }

    @GetMapping()
    ResponseEntity<ApiResponse<MicrobiologyMiscSetupDto>> getMicrobiologyMiscSetup(@RequestParam String id) {
        log.info("req get MicrobiologyMiscSetup by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(microbiologyMiscSetupService.getMicrobiologyMiscSetup(id));
    }
    // ###use_pagination
    @GetMapping("/all")
    ResponseEntity<ApiResponse<List<MicrobiologyMiscSetupDto>>> getMicrobiologyMiscSetup() {
        log.info("req get MicrobiologyMiscSetup by id   : ");
        return apiResponseEntityFactory.getResponse(microbiologyMiscSetupService.getAllMicrobiologyMiscSetup());
    }
    // ###use_pagination
    @GetMapping("/by-key")
    ResponseEntity<ApiResponse<List<MicrobiologyMiscSetupDto>>> findMicrobiologyMiscSetupByKey(@RequestParam("key") MBMiscKey key) {
        log.info("req get findMicrobiologyMiscSetupByIndicator by key {}: ", key);
        return apiResponseEntityFactory.getResponse(microbiologyMiscSetupService.getMicrobiologyMiscSetupByKey(key));
    }
    // ###use_pagination
    @GetMapping("/by-indicator")
    ResponseEntity<ApiResponse<List<MicrobiologyMiscSetupDto>>> findMicrobiologyMiscSetupByIndicator(@RequestParam("indicator") MBMiscIndicator indicator) {
        log.info("req get findMicrobiologyMiscSetupByIndicator by indicator   :  {}", indicator);
        return apiResponseEntityFactory.getResponse(
                microbiologyMiscSetupService.getMicrobiologyMiscSetupByIndicator(indicator));
    }
    // ###use_pagination
    @GetMapping("/by-key-indicator")
    ResponseEntity<ApiResponse<List<MicrobiologyMiscSetupDto>>> getMicrobiologyMiscSetupByKeyAndIndicator(
            @RequestParam("key") MBMiscKey key, @RequestParam("indicator") MBMiscIndicator indicator) {
        log.info("req get getMicrobiologyMiscSetupByKeyAndIndicator by  key indicator   : {} {}", key, indicator);
        return apiResponseEntityFactory.getResponse(
                microbiologyMiscSetupService.getMicrobiologyMiscSetupByKeyAndIndicator(key, indicator));
    }

    @DeleteMapping()
    ResponseEntity<ApiResponse<Object>> deleteTestSampleSetup(@RequestParam("id") String id) {
        log.info("req to delete id : {} : ", id);
        microbiologyMiscSetupService.deleteMicrobiologyMiscSetup(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Page<MicrobiologyMiscSetupDto>>> searchMicrobiologyMiscSetup(
            @RequestBody MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        return apiResponseEntityFactory.getResponse(microbiologyMiscSetupService.searchMiscSetup(microbiologyMiscSetupDto));
    }
}

