package co.egen.somch.lis.service.MicrobiologyMiscSetup;

import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface MicrobiologyMiscSetupService {
    MicrobiologyMiscSetupDto saveMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto);

    MicrobiologyMiscSetupDto updateMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto);

    void deleteMicrobiologyMiscSetup(String id);

    MicrobiologyMiscSetupDto getMicrobiologyMiscSetup(String id);

    List<MicrobiologyMiscSetupDto> getAllMicrobiologyMiscSetup();

    List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByKey(String key);

    List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByIndicator(String key);

    List<MicrobiologyMiscSetupDto> getMicrobiologyMiscSetupByKeyAndIndicator(String key, String indicator);

    Page<MicrobiologyMiscSetupDto> searchMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto);
}
