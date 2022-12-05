package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class MicrobiologyMiscSetupDto extends SearchDto {

    private String id;
    private String key;
    private String value;
    private String indicator;
    private Boolean enabled;

}
