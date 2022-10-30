package co.egen.somch.lis.service.resourceWiseAccess;

import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;

import java.util.List;

public interface ResourceWiseAccessService {
    List<String> resourceAccessList(List<ResourceWiseAccessEnum> searchRequest);
}
