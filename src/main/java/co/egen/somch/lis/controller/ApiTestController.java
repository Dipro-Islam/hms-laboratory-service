package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.dto.TestTemplateSearchDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testTemplateSetup.TestTemplateSetupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping()
public class ApiTestController {
    private final TestTemplateSetupService testTemplateSetupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;


    @GetMapping("/test")
    ResponseEntity<ApiResponse<String>> test() {

        return apiResponseEntityFactory.getResponse("Api test success");
    }


}
