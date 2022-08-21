package co.egen.somch.lis.service.reportTemplate;

import co.egen.somch.lis.controller.requestDto.ReportTemplateSearchDto;
import co.egen.somch.lis.controller.responseDto.DepartmentDto;
import co.egen.somch.lis.controller.responseDto.ReportTemplateDto;
import co.egen.somch.lis.controller.responseDto.TestAttributeDto;
import co.egen.somch.lis.controller.responseDto.TestDto;
import co.egen.somch.lis.dto.ReportTemplateDetailDto;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.repository.ReportTemplateRepository;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.service.transform.ReportTemplateTransform;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportTemplateService {

    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;
    private final ReportTemplateRepository reportTemplateRepository;

    public List<DepartmentDto> getDepartmentList() {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem ti = QTestItem.testItem;
        var tupleList = query
                .select(ti.departmentId, ti.departmentName)
                .from(ti)
                .distinct()
                .fetch();
        List<DepartmentDto> dtoList = new ArrayList<>();
        tupleList.forEach(tuple -> dtoList.add(new DepartmentDto(tuple.get(ti.departmentId), tuple.get(ti.departmentName))));

        return dtoList;
    }

    public List<TestDto> getTestList(String departmentId) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem ti = QTestItem.testItem;
        var tupleList = query
                .select(ti.id, ti.itemId, ti.itemName)
                .from(ti)
                .where(ti.departmentId.eq(departmentId).and(ti.enabled.eq(true)))
                .distinct()
                .fetch();
        List<TestDto> dtoList = new ArrayList<>();
        tupleList.forEach(tuple -> dtoList.add(new TestDto(tuple.get(ti.id), tuple.get(ti.itemId), tuple.get(ti.itemName))));

        return dtoList;
    }

    @Transactional
    public Boolean saveReportTemplate(ReportTemplateDetailDto request) {
        if (entityValidationService.validateDuplicateReportTemplate(request)) {
            return false;
        } else {
            var reportTemplate = ReportTemplateTransform.toReportTemplate(new ReportTemplate(), request);
            reportTemplate.setEnabled(request.getEnabled());
            reportTemplateRepository.save(reportTemplate);
            return true;

        }
    }

    @Transactional
    public Page<ReportTemplateDto> getReportTemplateList(ReportTemplateSearchDto search) {
        JPAQuery<ReportTemplate> query = new JPAQuery<>(entityManager);
        QReportTemplate rt = QReportTemplate.reportTemplate;



        if (search.getSize()>0) {
            Pageable pageable = PageRequest.of(search.getPage(), search.getSize());
            var reportTemplateList = query
                    .from(rt)
                    .where(rt.testItem.id.eq(search.getTestItemId()))
                    .limit(pageable.getPageSize())
                    .offset(pageable.getOffset())
                    .fetch()
                    .stream()
                    .map(reportTemplate -> ReportTemplateTransform.toReportTemplateDto(reportTemplate, new ReportTemplateDto()))
                    .collect(Collectors.toList());
            return new PageImpl<>(reportTemplateList, pageable, query.fetchCount());
        } else {
            var reportTemplateList = query
                    .from(rt)
                    .where(rt.testItem.id.eq(search.getTestItemId()).and(rt.enabled.eq(true)))
                    .fetch()
                    .stream()
                    .map(reportTemplate -> ReportTemplateTransform.toReportTemplateDto(reportTemplate, new ReportTemplateDto()))
                    .collect(Collectors.toList());
            return new PageImpl<>(reportTemplateList);
        }
    }

    @Transactional
    public ReportTemplateDetailDto getReportTemplate(String id) {
        var reportTemplate = entityValidationService.validateReportTemplate(id);
        return ReportTemplateTransform.toReportTemplateDetailDto(reportTemplate, new ReportTemplateDetailDto());
    }
}
