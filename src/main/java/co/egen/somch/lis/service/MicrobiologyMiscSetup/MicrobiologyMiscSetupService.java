package co.egen.somch.lis.service.MicrobiologyMiscSetup;

import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.enums.MBMiscIndicator;
import co.egen.somch.lis.enums.MBMiscKey;
import org.springframework.data.domain.Page;

import java.util.List;

public interface MicrobiologyMiscSetupService {
    MicrobiologyMiscSetupDto saveMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto);

    MicrobiologyMiscSetupDto updateMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto);

    void deleteMicrobiologyMiscSetup(String id);

    MicrobiologyMiscSetupDto getMicrobiologyMiscSetup(String id);

    List<MicrobiologyMiscSetupDto> getAllMicrobiologyMiscSetup();

    List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByKey(MBMiscKey key);

    List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByIndicator(MBMiscIndicator indicator);

    List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByKeyAndIndicator(MBMiscKey key, MBMiscIndicator indicator);

    Page<MicrobiologyMiscSetupDto> searchMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto);
}
