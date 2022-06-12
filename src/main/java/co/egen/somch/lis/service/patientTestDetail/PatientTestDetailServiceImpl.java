package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.lis.repository.PatientTestDetailRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Slf4j
@Service
public class PatientTestDetailServiceImpl implements PatientTestDetailService {

    private final PatientTestDetailRepository patientTestDetailRepository;
}
