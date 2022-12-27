package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.MBMiscIndicator;
import co.egen.somch.lis.enums.MBMiscKey;
import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class MicrobiologyMiscSetupDto extends SearchDto {

    private String id;

    @Enumerated(EnumType.STRING)
    private MBMiscKey key;

    private String value;

    @Enumerated(EnumType.STRING)
    private MBMiscIndicator indicator;

    private Boolean enabled;

}
