package co.egen.somch.lis.controller;

import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.service.resourceWiseAccess.ResourceWiseAccessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/resource-wise-access", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class ResourceWiseAccessController {

    private final ApiResponseEntityFactory responseFactory;
    private final ResourceWiseAccessService resourceWiseAccessService;

    @PostMapping()
    public ResponseEntity<ApiResponse<List<String>>> searchResourceWiseAccessList(@RequestBody List<ResourceWiseAccessEnum> searchRequest) {
        log.info("search ResourceWiseAccessList", searchRequest);
        return responseFactory.getResponse(resourceWiseAccessService.resourceAccessList(searchRequest));
    }
}
