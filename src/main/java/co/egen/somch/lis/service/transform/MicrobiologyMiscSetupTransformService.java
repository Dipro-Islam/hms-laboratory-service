package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MicrobiologyMiscSetupTransformService {
    public static MicrobiologyMiscSetupDto toMicrobiologyMiscSetupDto(MicrobiologyMiscSetup microbiologyMiscSetup, MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        if(Objects.isNull(microbiologyMiscSetup)) {
            return null;
        }
        return microbiologyMiscSetupDto.setId(microbiologyMiscSetup.getId())
                .setKey(microbiologyMiscSetup.getKey())
                .setValue(microbiologyMiscSetup.getValue())
                .setIndicator(null != microbiologyMiscSetup.getIndicator() ? microbiologyMiscSetup.getIndicator() : null)
                .setEnabled(microbiologyMiscSetup.getEnabled());

    }

    public static MicrobiologyMiscSetup toMicrobiologyMiscSetup(MicrobiologyMiscSetup microbiologyMiscSetup, MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        if(Objects.isNull(microbiologyMiscSetupDto)) {
            return null;
        }
        return microbiologyMiscSetup.setId(microbiologyMiscSetupDto.getId())
                .setKey(microbiologyMiscSetupDto.getKey())
                .setValue(microbiologyMiscSetupDto.getValue())
                .setIndicator(null != microbiologyMiscSetupDto.getIndicator() ? microbiologyMiscSetupDto.getIndicator() : null);

    }

    public static List<MicrobiologyMiscSetupDto> toMicrobiologyMiscSetupDtoList(List<MicrobiologyMiscSetup> microbiologyMiscSetupList, List<MicrobiologyMiscSetupDto> microbiologyMiscSetupDtoList) {
        microbiologyMiscSetupList.forEach(microbiologyMiscSetup -> {
            microbiologyMiscSetupDtoList.add(toMicrobiologyMiscSetupDto(microbiologyMiscSetup, new MicrobiologyMiscSetupDto()));
        });
        return microbiologyMiscSetupDtoList;
    }

    public static List<MicrobiologyMiscSetupDto> toMicrobiologyMiscSetupDtoList(Iterable<MicrobiologyMiscSetup> microbiologyMiscSetupList, List<MicrobiologyMiscSetupDto> microbiologyMiscSetupDtoList) {
        microbiologyMiscSetupList.forEach(microbiologyMiscSetup -> {
            microbiologyMiscSetupDtoList.add(toMicrobiologyMiscSetupDto(microbiologyMiscSetup, new MicrobiologyMiscSetupDto()));
        });
        return microbiologyMiscSetupDtoList;
    }

    public static Page<MicrobiologyMiscSetupDto> toMicrobiologyMiscSetupDtoPage(Page<MicrobiologyMiscSetup> microbiologyMiscSetups, Pageable pageable) {
        List<MicrobiologyMiscSetupDto> microbiologyMiscSetupDtoArrayList = new ArrayList<>();
        return new PageImpl<>(toMicrobiologyMiscSetupDtoList(microbiologyMiscSetups.getContent(), microbiologyMiscSetupDtoArrayList), pageable, microbiologyMiscSetups.getTotalElements());
    }
}
