package co.egen.somch.lis.security_config;


import co.egen.somch.common.dto.registration_service.ApiInfoDto;
import co.egen.somch.common.security_config.PermissionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

  public List<String> getAllAccessRoleList(){
    return List.of("system-admin"  );
  }

  public List<ApiInfoDto> getPermitAllUriList(){
    List<ApiInfoDto> permitAllApiInfoDtoList= List.of(
      new ApiInfoDto("get","/api/v1/lis/swagger-ui/index.html"),
      new ApiInfoDto("get","/api/v1/lis/swagger-ui/swagger-ui.css"),
      new ApiInfoDto("get","/api/v1/lis/swagger-ui/swagger-ui-bundle.js"),
      new ApiInfoDto("get","/api/v1/lis/swagger-ui/swagger-ui-standalone-preset.js"),
      new ApiInfoDto("get","/api/v1/lis/swagger-ui/index.css"),
      new ApiInfoDto("get","/api/v1/lis/swagger-ui/swagger-initializer.js"),
      new ApiInfoDto("get","/api/v1/lis/v3/api-docs/swagger-config"),
      new ApiInfoDto("get","/api/v1/lis/swagger-ui/favicon-32x32.png"),
      new ApiInfoDto("get","/api/v1/lis/v3/api-docs"),
      new ApiInfoDto("post","/api/v1/lis/test-with-out-auth"),
      new ApiInfoDto("post","/api/v1/lis/analyzer-test/order"),
      new ApiInfoDto("post","/api/v1/lis/analyzer-test/result")
    );

    return permitAllApiInfoDtoList;
  }

  public List<ApiInfoDto> getAuthenticateOnlyUriList(){
    return List.of();
  }

}
