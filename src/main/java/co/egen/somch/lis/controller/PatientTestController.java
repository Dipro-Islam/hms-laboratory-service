package co.egen.somch.lis.controller;

import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.patientTest.PatientTestService;
import javassist.bytecode.DuplicateMemberException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/patient-test")
@Slf4j
@RequiredArgsConstructor
public class PatientTestController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    private final PatientTestService patientTestService;

    @PostMapping("/with-detail-by-invoice")
    public ResponseEntity<ApiResponse<PatientTestDto>> saveWithDetailByInvoice(@Valid @RequestBody InvoiceDto invoiceDto) {
        invoiceDto.setPrescriptionId("duct_tape"); // todo remove
        if(Objects.isNull(invoiceDto.getPatientId())) throw new UserInformException("Patient id can not be null");
        if(Objects.isNull(invoiceDto.getPrescriptionId())) throw new UserInformException("Prescription id can not be null");
        if(Objects.isNull(invoiceDto.getId())) throw new UserInformException("Invoice id can not be null");
        if(Objects.isNull(invoiceDto.getInvoiceNcId())) throw new UserInformException("Invoice Nc id can not be null");

        log.info("Saving invoiceDto", invoiceDto);
        return apiResponseEntityFactory.saveResponse(
          StatusEnum.SAVE_SUCCESSFULLY.getValue(), patientTestService.saveWithDetailByInvoice(invoiceDto));
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<PatientTestDto>> save(@Valid @RequestBody PatientTestDto patientTestDto) throws DuplicateMemberException {
        log.info("Saving patientTest", patientTestDto);
        return apiResponseEntityFactory.saveResponse(
          StatusEnum.SAVE_SUCCESSFULLY.getValue(), patientTestService.save(patientTestDto));
    }

    @PutMapping()
    public ResponseEntity<ApiResponse<PatientTestDto>> update(@Valid @RequestBody PatientTestDto patientTestDto) {
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                patientTestService.update(patientTestDto));
    }

    @DeleteMapping()
    public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
        patientTestService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<PatientTestDto>> getById(@RequestParam("id") String id) {
        return apiResponseEntityFactory.getResponse(patientTestService.getById(id));
    }

    @GetMapping("/by-test-detail-id")
    public ResponseEntity<ApiResponse<PatientTestDto>> getByTestDetailId(@RequestParam("id") String id) {
        return apiResponseEntityFactory.getResponse(patientTestService.getByTestDetailId(id));
    }

    @PostMapping("/search-patient-test")
    public ResponseEntity<ApiResponse<PatientTestDto>> searchPatientTest(@RequestBody PatientTestDto patientTestDto) {
        return apiResponseEntityFactory.getResponse(patientTestService.searchPatientTest(patientTestDto));
    }

    @PutMapping("/cancel-patient-test-details")
    public ResponseEntity<ApiResponse<List<String>>> cancelPatientTest(@RequestBody List<String> invoiceDetailIdList) {
        if (ObjectUtils.isEmpty(invoiceDetailIdList)) {
            throw new RuntimeException("Cancellation Invoice Detail Id list cannot be empty");
        }
        var cancelledInvoiceDetailList = patientTestService.cancelBilling(invoiceDetailIdList);
        if (cancelledInvoiceDetailList.size() > 0) {
            return apiResponseEntityFactory.updateResponse(
              "Listed item(s) has been cancelled", cancelledInvoiceDetailList);
        } else {
            return apiResponseEntityFactory.updateResponse("There is no invoice item to be cancelled");
        }
    }
}
