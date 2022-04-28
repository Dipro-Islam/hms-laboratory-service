package co.egen.somch.lis.service.predicate;

public class AnalyzerSetupPredicateService {
	
	//private final static QDepartment qDepartment = QDepartment.department;
	
	/*public static Predicate departmentSearch (DepartmentSearchDto departmentSearchDto) {
		String searchTerm = departmentSearchDto.getSearchTerm();
		BooleanBuilder builder = new BooleanBuilder();
		if (StringUtils.isNotEmpty(departmentSearchDto.getSearchTerm())) {
			builder.or(qDepartment.name.containsIgnoreCase(searchTerm));
			builder.or(qDepartment.departmentParentId.containsIgnoreCase(searchTerm));
		}
		builder.and(qDepartment.enabled.eq(true));
		return builder;
	}*/
}
