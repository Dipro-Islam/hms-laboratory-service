package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.dto.TestTemplateSearchDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testTemplateSetup.TestTemplateSetupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping
@Slf4j
@RequiredArgsConstructor
public class ApiTestController {

    @Autowired
    private  ApiResponseEntityFactory responseFactory;

    @Autowired
    private CurrentEmployeeProvider currentEmployeeProvider;

    @Value("${profilename}")
    private String profileName;

    @PostMapping("/test-with-out-auth")
    public ResponseEntity<ApiResponse<String>> testWithoutAuth() {
        return responseFactory.getResponse("test success with profile "+ profileName + " with time "
          + LocalDateTime.now());
    }


}
