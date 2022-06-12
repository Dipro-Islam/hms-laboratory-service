package co.egen.somch.lis.service.patientTest;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.repository.PatientTestRepository;
import co.egen.somch.lis.service.predicate.PatientTestPredicate;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Slf4j
@AllArgsConstructor
@Service
public class PatientTestServiceImpl implements PatientTestService {
    private final PatientTestRepository patientTestRepository;

    @Override
    public PatientTestDto save(PatientTestDto patientTestDto) {
        return null;
    }

    @Override
    public PatientTestDto update(PatientTestDto patientTestDto) {
        return null;
    }

    @Override
    public void delete(String id) {
        patientTestRepository.deleteById(id);
    }

    @Override
    public PatientTestDto getById(String id) {
        if(StringUtils.isBlank(id)) {
            throw new NotFoundException(String.format("patientId cannot be empty [%s]",id));
        }
        PatientTest patientTest = patientTestRepository.findById(id).orElseThrow();
        var patientTestDto= new PatientTestDto();
        BeanUtils.copyProperties(patientTest, patientTestDto);
        return patientTestDto;
    }

    @Override
    public PatientTestDto searchPatientTest(PatientTestDto patientTestDto) {
        Predicate predicate = PatientTestPredicate.searchPatientTest(patientTestDto);
        var patientTestDto1= new PatientTestDto();
        BeanUtils.copyProperties(patientTestRepository.findOne(predicate).orElseThrow(), patientTestDto1);
        return patientTestDto1;
    }
}
