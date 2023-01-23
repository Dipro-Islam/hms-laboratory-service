package co.egen.somch.lis.controller.responseDto;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.lis.enums.LaboratoryLookupEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class LaboratoryLookupDetailByLookupEnumResponse<T> {

	private LaboratoryLookupEnum key;

	private List<T> list;
	
}
