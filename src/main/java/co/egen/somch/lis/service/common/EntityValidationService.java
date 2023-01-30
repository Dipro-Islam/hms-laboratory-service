package co.egen.somch.lis.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.ReportTemplateDetailDto;
import co.egen.somch.lis.entity.LaboratoryLookupDetail;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.ReportTemplate;
import co.egen.somch.lis.repository.LaboratoryLookupDetailRepository;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.repository.ReportTemplateRepository;
import co.egen.somch.lis.service.predicate.ReportTemplatePredicateService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EntityValidationService {

    private final ReportTemplateRepository reportTemplateRepository;
    private final PatientTestDetailRepository patientTestDetailRepository;
    private final PatientTestResultRepository patientTestResultRepository;
    private final LaboratoryLookupDetailRepository laboratoryLookupDetailRepository;

    public Boolean validateDuplicateReportTemplate(ReportTemplateDetailDto search) {
        Predicate predicate = ReportTemplatePredicateService.searchDuplicate(search);
        var result = reportTemplateRepository.findOne(predicate)
                .orElse(null);
        return ObjectUtils.isNotEmpty(result);

    }

    public ReportTemplate validateReportTemplate(String id) {
        Objects.requireNonNull(id);
        return reportTemplateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Template not found with id: [%s]", id)));

    }

    public PatientTestDetail validatePatientTestDetail(String id) {
        Objects.requireNonNull(id);
        return patientTestDetailRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Patient Test detail not found with id: [%s]", id)));
    }

    public PatientTestResult validatePatientTestResult(String id) {
        Objects.requireNonNull(id);
        return patientTestResultRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Patient Test Result not found with id: [%s]", id)));
    }

    public LaboratoryLookupDetail validateLaboratoryLookupDetail(String id) {
        Objects.requireNonNull(id);
        return laboratoryLookupDetailRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("LaboratoryLookupDetail not found with id: [%s]", id)));
    }
}
