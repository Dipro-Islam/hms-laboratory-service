package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Slf4j
@Service
public class PatientTestDetailServiceImpl implements PatientTestDetailService {

    private final PatientTestDetailRepository patientTestDetailRepository;

    @Override
    public PatientTestDetailDto save(PatientTestDetailDto patientTestDetailDto) {
        return null;
    }

    @Override
    public PatientTestDetailDto update(PatientTestDetailDto patientTestDetailDto) {
        return null;
    }

    @Override
    public void delete(String id) {
        patientTestDetailRepository.deleteById(id);
    }

    @Override
    public PatientTestDetailDto getById(String id) {
        if(StringUtils.isBlank(id)) {
            throw new NotFoundException(String.format("patientId cannot be empty [%s]",id));
        }
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(id).orElseThrow();
        return PatientTestDetailTransformService.toPatientTestDetailDto(patientTestDetail, new PatientTestDetailDto());
    }

    @Override
    public Page<PatientTestDetailDto> searchPatientTestDetailPage(PatientTestDetailDto patientTestDetailDto) {

        return null;
    }
}
