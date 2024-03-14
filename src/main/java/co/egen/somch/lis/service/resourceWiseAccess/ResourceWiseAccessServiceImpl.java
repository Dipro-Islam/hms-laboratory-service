package co.egen.somch.lis.service.resourceWiseAccess;


import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.lis.dto.EmployeeDepartmentDto;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
@org.springframework.transaction.annotation.Transactional
public class ResourceWiseAccessServiceImpl implements ResourceWiseAccessService {

    private final RegistrationSupport registrationSupport;

    public List<String> resourceAccessList(List<ResourceWiseAccessEnum> searchRequest) {
        List<EmployeeDepartmentDto> employeeDepartmentDtoList = registrationSupport.getEmployeeDepartmentList(searchRequest);
        List<String> departmentAccessKeyList = new ArrayList<>();
        employeeDepartmentDtoList.forEach(employeeDepartmentDto -> {
            if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_COLLECT_SAMPLE_IN_PATHOLOGY.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.PENDING.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_RECEIVE_SAMPLE_IN_PATHOLOGY.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.SAMPLE_COLLECTION.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_PREPARE_RESULT_IN_PATHOLOGY.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.SAMPLE_RECEIVED.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_VERIFY_RESULT_IN_PATHOLOGY.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.RESULT_ENTRY.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_FINALIZE_RESULT_IN_PATHOLOGY.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_VERIFIED.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_ADDENDUM_RESULT_IN_PATHOLOGY.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_FINALIZED.toString());
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_PRINTED.toString());
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_ADDENDUM.toString());
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_RECEIVED.toString());
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_DELIVERED.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_PRINT_REPORT_IN_PATHOLOGY.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_FINALIZED.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_RECEIVE_REPORT.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_PRINTED.toString());
            } else if (employeeDepartmentDto.getResourceWiseAccessEnumKey().equals(ResourceWiseAccessEnum.CAN_DELIVERY_REPORT.toString())) {
                departmentAccessKeyList.add(PathologyStatusEnum.REPORT_RECEIVED.toString());
            }
        });
        return departmentAccessKeyList.stream().distinct().collect(Collectors.toList());
    }
}
