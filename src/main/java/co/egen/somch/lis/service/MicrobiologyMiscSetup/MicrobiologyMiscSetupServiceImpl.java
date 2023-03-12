package co.egen.somch.lis.service.MicrobiologyMiscSetup;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import co.egen.somch.lis.enums.MBMiscIndicator;
import co.egen.somch.lis.enums.MBMiscKey;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.MicrobiologyMiscSetupRepository;
import co.egen.somch.lis.service.predicate.MicrobiologyMiscSetupPredicate;
import co.egen.somch.lis.service.transform.MicrobiologyMiscSetupTransformService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class MicrobiologyMiscSetupServiceImpl implements MicrobiologyMiscSetupService {
    private final MicrobiologyMiscSetupRepository microbiologyMiscSetupRepository;


    @Override
    public MicrobiologyMiscSetupDto saveMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        log.info("save MicrobiologyMiscSetup");
        MicrobiologyMiscSetup microbiologyMiscSetup = new MicrobiologyMiscSetup();
        microbiologyMiscSetup = MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(microbiologyMiscSetup, microbiologyMiscSetupDto);
        microbiologyMiscSetup.setEnabled(microbiologyMiscSetupDto.getEnabled());
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyMiscSetupRepository.save(microbiologyMiscSetup), microbiologyMiscSetupDto);
    }

    @Override
    public MicrobiologyMiscSetupDto updateMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        log.info("updateMicrobiologyMiscSetup");
        MicrobiologyMiscSetup microbiologyMiscSetup = new MicrobiologyMiscSetup();
        microbiologyMiscSetup = MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(microbiologyMiscSetup, microbiologyMiscSetupDto);
        microbiologyMiscSetup.setEnabled(microbiologyMiscSetupDto.getEnabled());
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyMiscSetupRepository.save(microbiologyMiscSetup), microbiologyMiscSetupDto);
    }

    @Override
    public void deleteMicrobiologyMiscSetup(String id) {
        log.info("deleteMicrobiologyMiscSetup");
        microbiologyMiscSetupRepository.deleteById(id);
    }

    @Override
    public List<MicrobiologyMiscSetupDto> getAllMicrobiologyMiscSetup() {
        log.info("getAllMicrobiologyMiscSetup");
        List<MicrobiologyMiscSetupDto> microbiologyMiscSetupDtoArrayList = new ArrayList<>();
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDtoList(microbiologyMiscSetupRepository.findAll(), microbiologyMiscSetupDtoArrayList);
    }

    @Override
    public List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByKey(MBMiscKey key) {
        log.info("getAllMicrobiologyMiscSetup");
        List<MicrobiologyMiscSetupDto> microbiologyMiscSetupDtoArrayList = new ArrayList<>();
        Predicate microbiologySetupByKeySearchPredicate = MicrobiologyMiscSetupPredicate.findByKey(key);
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDtoList(microbiologyMiscSetupRepository.findAll(microbiologySetupByKeySearchPredicate), microbiologyMiscSetupDtoArrayList);
    }

    @Override
    public List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByIndicator(MBMiscIndicator key) {
        log.info("getAllMicrobiologyMiscSetup");
        List<MicrobiologyMiscSetupDto> microbiologyMiscSetupDtoArrayList = new ArrayList<>();
        Predicate microbiologySetupByIndicatorSearchPredicate = MicrobiologyMiscSetupPredicate.findByIndicator(key);
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDtoList(microbiologyMiscSetupRepository.findAll(microbiologySetupByIndicatorSearchPredicate), microbiologyMiscSetupDtoArrayList);
    }

    @Override
    public List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByKeyAndIndicator(MBMiscKey key, MBMiscIndicator indicator) {
        log.info("getMicrobiologyMiscSetupByKeyAndIndicator {} {}", key, indicator);
        List<MicrobiologyMiscSetupDto> microbiologyMiscSetupDtoArrayList = new ArrayList<>();
        Predicate microbiologySetupByIndicatorSearchPredicate = MicrobiologyMiscSetupPredicate.findByKeyAndIndicator(key, indicator);
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDtoList(microbiologyMiscSetupRepository.findAll(microbiologySetupByIndicatorSearchPredicate), microbiologyMiscSetupDtoArrayList);
    }

    @Override
    public MicrobiologyMiscSetupDto getMicrobiologyMiscSetup(String id) {
        log.info("getMicrobiologyMiscSetup");
        MicrobiologyMiscSetupDto testTemplateDto = new MicrobiologyMiscSetupDto();
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyMiscSetupRepository.findById(id).orElseThrow(() -> new NotFoundException("MicrobiologyMiscSetup", "id", id)), testTemplateDto);
    }

    @Override
    public Page<MicrobiologyMiscSetupDto> searchMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        if (microbiologyMiscSetupDto == null) {
            throw new UserInformException("microbiologyMiscSetupDto cannot be empty!");
        }
        List<String> keys = new ArrayList<>();
        for (MBMiscKey value : MBMiscKey.values()) {
            keys.add(value.name());
        }
        Pageable pageable = PageRequest.of(microbiologyMiscSetupDto.getPage(), microbiologyMiscSetupDto.getSize(), Sort.by("key").ascending());
        Predicate searchMicrobiologyMiscSetup = MicrobiologyMiscSetupPredicate.searchMicrobiologyMiscSetup(microbiologyMiscSetupDto);
        return MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDtoPage(microbiologyMiscSetupRepository.findAll(searchMicrobiologyMiscSetup, pageable), pageable);
    }
}
