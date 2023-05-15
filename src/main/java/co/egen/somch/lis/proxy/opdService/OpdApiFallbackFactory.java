package co.egen.somch.lis.proxy.opdService;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.InvoiceDto;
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
            public ResponseEntity<ApiResponse<InvoiceDto>> getPrescriptionInfo(String prescriptionId) {
                return apiResponseEntityFactory.errorResponse("Opd service Error!");
            }
        };
    }
}
