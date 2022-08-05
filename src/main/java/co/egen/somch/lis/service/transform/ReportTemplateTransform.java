package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.controller.responseDto.ReportTemplateDto;
import co.egen.somch.lis.dto.ReportTemplateDetailDto;
import co.egen.somch.lis.entity.ReportTemplate;
import co.egen.somch.lis.entity.TestItemAttribute;

public class ReportTemplateTransform {

    public static ReportTemplate toReportTemplate(ReportTemplate entity, ReportTemplateDetailDto dto) {
        return entity.setId(dto.getId())
                .setTestItemAttribute(new TestItemAttribute().setId(dto.getTestAttributeId()))
                .setReportTemplateName(dto.getReportTemplateName())
                .setReportText(dto.getReportText())
                .setIsDefault(dto.getIsDefault())
                .setIsSharable(dto.getIsSharable());
    }

    public static ReportTemplateDto toReportTemplateDto(ReportTemplate entity, ReportTemplateDto dto) {
        return dto.setId(entity.getId())
                .setReportTemplateName(entity.getReportTemplateName())
                .setEnabled(entity.getEnabled())
                .setIsDefault(entity.getIsDefault())
                .setIsSharable(entity.getIsSharable());
    }

    public static ReportTemplateDetailDto toReportTemplateDetailDto(ReportTemplate entity, ReportTemplateDetailDto dto) {
        return dto.setId(entity.getId())
                .setTestAttributeId(entity.getTestItemAttribute().getId())
                .setReportTemplateName(entity.getReportTemplateName())
                .setReportText(entity.getReportText())
                .setEnabled(entity.getEnabled())
                .setIsDefault(entity.getIsDefault())
                .setIsSharable(entity.getIsSharable());
    }
}
