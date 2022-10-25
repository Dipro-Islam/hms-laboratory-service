package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.dto.TestTemplateSearchDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testTemplateSetup.TestTemplateSetupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api-test")
@Slf4j
@RequiredArgsConstructor
public class ApiTestController {


    @Value("${spring.profiles.active}")
    private String profile;

    @PostMapping("/test1")
    public ResponseEntity<String> test1() {
        return new ResponseEntity<>(profile, new HttpHeaders(), HttpStatus.OK);
    }

}
