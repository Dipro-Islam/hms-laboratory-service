package co.egen.somch.lis.proxy.opdService;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class OpdApiFallbackFactory implements FallbackFactory<OpdApi> {

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @Override
    public OpdApi create(Throwable cause) {
        return new OpdApi() {

            @Override
            public ResponseEntity<ApiResponse<PrescriptionDto>> getPrescriptionInfo(PrescriptionSearchDto searchDto) {
                return apiResponseEntityFactory.errorResponse("Opd service Error!");
            }
        };
    }
}
