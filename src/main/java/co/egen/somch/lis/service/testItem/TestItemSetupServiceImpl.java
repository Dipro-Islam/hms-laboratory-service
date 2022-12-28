package co.egen.somch.lis.service.testItem;

import co.egen.somch.common.enums.billing_service.LisDepartmentEnum;
import co.egen.somch.lis.dto.TestDetailBillingRequestDto;
import co.egen.somch.lis.dto.TestDetailForBillingDto;
import co.egen.somch.lis.dto.TestDetailForPrescriptionDto;
import co.egen.somch.lis.dto.TestDetailSearchDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemSearchDto;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.entity.QTestSampleContainer;
import co.egen.somch.lis.entity.QTestTemplate;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestTemplate;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.projection.QTestItemProjection;
import co.egen.somch.lis.projection.TestItemProjection;
import co.egen.somch.lis.repository.TestItemRepository;
import co.egen.somch.lis.repository.TestTemplateRepository;
import co.egen.somch.lis.service.predicate.TestItemPredicateService;
import co.egen.somch.lis.service.transform.TestItemTransformSetupService;
import co.egen.somch.lis.utils.Constants;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@AllArgsConstructor
public class TestItemSetupServiceImpl implements TestItemSetupService {
    private final TestItemRepository testItemRepository;
    private final EntityManager entityManager;

    private final TestTemplateRepository testTemplateRepository;

    @Override
    public TestItemDto saveTestItemSetup(TestItemDto testItemDto) {
        TestItem testItem = TestItemTransformSetupService.toTestItem(new TestItem(), testItemDto);
        TestTemplate testTemplate = testTemplateRepository.findByTemplateName(testItemDto.getTemplateName().getValue()).orElseThrow(() -> new NotFoundException("Template", "Template Name", testItemDto.getTemplateName()));
        testItem.setTestTemplate(testTemplate);
        testItem.setTestTemplateId(testTemplate.getId());
        return TestItemTransformSetupService.toTestItemDto(testItemRepository.save(testItem), new TestItemDto());
    }

    @Override
    public TestItemDto updateTestItemSetup(TestItemDto testItemDto) {
        TestItem testItem = testItemRepository.save(TestItemTransformSetupService.toTestItem(new TestItem(), testItemDto));
        TestTemplate testTemplate = testTemplateRepository.findByTemplateName(testItemDto.getTemplateName().getValue()).orElseThrow(() -> new NotFoundException("Template", "Template Name", testItemDto.getTemplateName()));
        testItem.setTestTemplate(testTemplate);
        testItem.setTestTemplateId(testTemplate.getId());
        return TestItemTransformSetupService.toTestItemDto(testItemRepository.save(testItem), new TestItemDto());
    }

    @Override
    public void deleteTestItemSetup(String id) {
        testItemRepository.deleteById(id);
    }

    @Override
    public Page<TestItemProjection> getAllTestItemSetup(TestItemSearchDto testItemSearchDto, Pageable pageable) {
        Predicate predicate = TestItemPredicateService.searchTestItemSetup(testItemSearchDto);
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestSample qTestSample = QTestSample.testSample;
        final QTestTemplate qTestTemplate = QTestTemplate.testTemplate;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final JPAQuery<TestItem> qTestItemJPAQuery = new JPAQuery<>(entityManager);
        qTestItemJPAQuery.from(qTestItem)
                .leftJoin(qTestSample).on(qTestItem.testSample.id.eq(qTestSample.id))
                .leftJoin(qTestTemplate).on(qTestItem.testTemplate.id.eq(qTestTemplate.id))
                .leftJoin(qTestSampleContainer).on(qTestItem.testSampleContainer.id.eq(qTestSampleContainer.id))
                .where(predicate).orderBy(qTestTemplate.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<TestItemProjection> testItemProjectionList = qTestItemJPAQuery.select(new QTestItemProjection(
                qTestItem.id,
                qTestItem.itemId,
                qTestItem.code,
                qTestItem.name,
                qTestItem.departmentId,
                qTestItem.departmentName,
                qTestItem.rate,
                qTestItem.sampleId,
                qTestItem.sampleContainerId,
                qTestItem.testTemplateId,
                qTestItem.normalReportTime,
                qTestItem.urgentReportTime,
                qTestItem.sampleCollectionNote,
                qTestItem.enabled,
                qTestItem.pathologyInd,
                qTestItem.laboratoryInd,
                qTestItem.bloodBankInd,
                qTestSample.sampleName,
                qTestTemplate.templateName,
                qTestSampleContainer.sampleContainerName
        )).fetch();
        return new PageImpl<>(testItemProjectionList, pageable, qTestItemJPAQuery.stream().count());
//        return TestItemTransformSetupService.toTestItemDtoPage(testItemRepository.findAll(predicate, pageable), pageable);
    }

    @Override
    public Page<TestItemProjection> getAllTestItemSetupByName(TestItemSearchDto testItemSearchDto, Pageable pageable) {
        Predicate predicate = TestItemPredicateService.searchTestItemSetupByName(testItemSearchDto);
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestSample qTestSample = QTestSample.testSample;
        final QTestTemplate qTestTemplate = QTestTemplate.testTemplate;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final JPAQuery<TestItem> qTestItemJPAQuery = new JPAQuery<>(entityManager);
        qTestItemJPAQuery.from(qTestItem)
                .leftJoin(qTestSample).on(qTestItem.testSample.id.eq(qTestSample.id))
                .leftJoin(qTestTemplate).on(qTestItem.testTemplate.id.eq(qTestTemplate.id))
                .leftJoin(qTestSampleContainer).on(qTestItem.testSampleContainer.id.eq(qTestSampleContainer.id))
                .where(predicate).orderBy(qTestTemplate.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<TestItemProjection> testItemProjectionList = qTestItemJPAQuery.select(new QTestItemProjection(
                qTestItem.id,
                qTestItem.itemId,
                qTestItem.code,
                qTestItem.name,
                qTestItem.departmentId,
                qTestItem.departmentName,
                qTestItem.rate,
                qTestItem.sampleId,
                qTestItem.sampleContainerId,
                qTestItem.testTemplateId,
                qTestItem.normalReportTime,
                qTestItem.urgentReportTime,
                qTestItem.sampleCollectionNote,
                qTestItem.enabled,
                qTestItem.pathologyInd,
                qTestItem.laboratoryInd,
                qTestItem.bloodBankInd,
                qTestSample.sampleName,
                qTestTemplate.templateName,
                qTestSampleContainer.sampleContainerName
        )).fetch();
        return new PageImpl<>(testItemProjectionList, pageable, testItemProjectionList.size());
//        return TestItemTransformSetupService.toTestItemDtoPage(testItemRepository.findAll(predicate, pageable), pageable);
    }

    @Override
    public Page<TestItemDto> getAllTestItemByEnabled(TestItemSearchDto testItemSearchDto, Pageable pageable) {
        Predicate predicate = TestItemPredicateService.searchEnabledTestItem(testItemSearchDto);
        Pageable pageable1 = PageRequest.of(testItemSearchDto.getPage(), testItemSearchDto.getSize(), Sort.by("name").ascending());
        return TestItemTransformSetupService.toTestItemDtoPage(testItemRepository.findAll(predicate, pageable1), pageable1);
    }

    @Override
    public List<TestItemProjection> getAllTestItemSetup() {
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestSample qTestSample = QTestSample.testSample;
        final QTestTemplate qTestTemplate = QTestTemplate.testTemplate;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final JPAQuery<TestItem> qTestItemJPAQuery = new JPAQuery<>(entityManager);
        qTestItemJPAQuery.from(qTestItem)
                .leftJoin(qTestSample).on(qTestItem.testSample.id.eq(qTestSample.id))
                .leftJoin(qTestTemplate).on(qTestItem.testTemplate.id.eq(qTestTemplate.id))
                .leftJoin(qTestSampleContainer).on(qTestItem.testSampleContainer.id.eq(qTestSampleContainer.id));

        List<TestItemProjection> testItemProjectionList = qTestItemJPAQuery.select(new QTestItemProjection(
                qTestItem.id,
                qTestItem.itemId,
                qTestItem.code,
                qTestItem.name,
                qTestItem.departmentId,
                qTestItem.departmentName,
                qTestItem.rate,
                qTestItem.sampleId,
                qTestItem.sampleContainerId,
                qTestItem.testTemplateId,
                qTestItem.normalReportTime,
                qTestItem.urgentReportTime,
                qTestItem.sampleCollectionNote,
                qTestItem.enabled,
                qTestItem.pathologyInd,
                qTestItem.laboratoryInd,
                qTestItem.bloodBankInd,
                qTestSample.sampleName,
                qTestTemplate.templateName,
                qTestSampleContainer.sampleContainerName
        )).fetch();
        return testItemProjectionList;
    }

    @Override
    public TestItemProjection getTestItemSetup(String id) {
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestSample qTestSample = QTestSample.testSample;
        final QTestTemplate qTestTemplate = QTestTemplate.testTemplate;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final JPAQuery<TestItem> qTestItemJPAQuery = new JPAQuery<>(entityManager);
        return qTestItemJPAQuery.from(qTestItem)
                .leftJoin(qTestSample).on(qTestItem.testSample.id.eq(qTestSample.id))
                .leftJoin(qTestTemplate).on(qTestItem.testTemplate.id.eq(qTestTemplate.id))
                .leftJoin(qTestSampleContainer).on(qTestItem.testSampleContainer.id.eq(qTestSampleContainer.id))
                .where(qTestItem.id.eq(id)).select(new QTestItemProjection(qTestItem.id,
                        qTestItem.itemId,
                        qTestItem.code,
                        qTestItem.name,
                        qTestItem.departmentId,
                        qTestItem.departmentName,
                        qTestItem.rate,
                        qTestItem.sampleId,
                        qTestItem.sampleContainerId,
                        qTestItem.testTemplateId,
                        qTestItem.normalReportTime,
                        qTestItem.urgentReportTime,
                        qTestItem.sampleCollectionNote,
                        qTestItem.enabled,
                        qTestItem.pathologyInd,
                        qTestItem.laboratoryInd,
                        qTestItem.bloodBankInd,
                        qTestSample.sampleName,
                        qTestTemplate.templateName,
                        qTestSampleContainer.sampleContainerName
                )).fetchFirst();
    }

    public TestItem getTestItemSetupEntity(String id) {
        return testItemRepository.findById(id).orElseThrow(() -> new NotFoundException("Test id", "id", id));
    }

    public List<TestDetailForPrescriptionDto> testDetailForPrescription(TestDetailSearchDto search) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem qTestItem = QTestItem.testItem;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        BooleanBuilder booleanBuilder1 = new BooleanBuilder();
        BooleanBuilder booleanBuilder2 = new BooleanBuilder();
        booleanBuilder1.and(qTestItem.name.containsIgnoreCase(search.getSearch()).or(qTestItem.code.containsIgnoreCase(search.getSearch())).or(qTestItem.departmentName.containsIgnoreCase(search.getSearch())));
        booleanBuilder2.and(qTestItem.enabled.eq(true));
        booleanBuilder.and(booleanBuilder1).and(booleanBuilder2);
        return query
                .from(qTestItem)
                .where(booleanBuilder)
                .fetch()
                .stream()
                .map(testItem -> TestItemTransformSetupService.toTestDetailForPrescriptionDto(testItem, new TestDetailForPrescriptionDto()))
                .collect(Collectors.toList());
    }

    public List<TestDetailForBillingDto> testDetailListForBilling(TestDetailSearchDto search) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem ti = QTestItem.testItem;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        BooleanBuilder booleanBuilder1 = new BooleanBuilder();
        BooleanBuilder booleanBuilder2 = new BooleanBuilder();
        BooleanBuilder booleanBuilder3 = new BooleanBuilder();
        if (null != search.getLisDepartmentEnums() && !search.getLisDepartmentEnums().isEmpty()) {
            for (LisDepartmentEnum lisDepartmentEnum : search.getLisDepartmentEnums()) {
                if (lisDepartmentEnum.getValue().equals(Constants.LABORATORY)) {
                    booleanBuilder.or(ti.laboratoryInd.eq(1));
                } else if (lisDepartmentEnum.getValue().equals(Constants.PATHOLOGY)) {
                    booleanBuilder.or(ti.pathologyInd.eq(1));
                } else if (lisDepartmentEnum.getValue().equals(Constants.BLOOD_BANK)) {
                    booleanBuilder.or(ti.bloodBankInd.eq(1));
                }
            }
        }

        if (StringUtils.isNotBlank(search.getSearch())) {
            booleanBuilder1.and(ti.name.containsIgnoreCase(search.getSearch()).or(ti.code.containsIgnoreCase(search.getSearch())).or(ti.departmentName.containsIgnoreCase(search.getSearch())));
        }
        if (StringUtils.isNotBlank(search.getTestNameOrCodeParam())) {
            booleanBuilder3.and(ti.name.containsIgnoreCase(search.getTestNameOrCodeParam()).or(ti.code.containsIgnoreCase(search.getTestNameOrCodeParam())));
        }
        booleanBuilder2.and(ti.enabled.eq(true));
        booleanBuilder.and(booleanBuilder1).and(booleanBuilder2).and(booleanBuilder3);

        return query
                .from(ti)
                .where(booleanBuilder)
                .fetch()
                .stream()
                .map(testItem -> TestItemTransformSetupService.toTestDetailForBillingDto(testItem, new TestDetailForBillingDto()))
                .collect(Collectors.toList());
    }

    public List<TestDetailForPrescriptionDto> testDetailByPrescription(TestDetailSearchDto search) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QPatientTest qPatientTest = QPatientTest.patientTest;
        QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        QTestItem qTestItem = QTestItem.testItem;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        BooleanBuilder booleanBuilder1 = new BooleanBuilder();
        BooleanBuilder booleanBuilder2 = new BooleanBuilder();
        booleanBuilder1.or(qPatientTest.prescriptionNcId.eq(search.getPrescriptionNcId()));
        booleanBuilder2.and(qTestItem.enabled.eq(true));
        booleanBuilder.and(booleanBuilder1).and(booleanBuilder2);

        return query
                .from(qTestItem)
                .join(qPatientTestDetail).on(qPatientTestDetail.testItemId.eq(qTestItem.id))
                .join(qPatientTest).on(qPatientTestDetail.patientTestId.eq(qPatientTest.id))
                .where(booleanBuilder)
                .fetch()
                .stream()
                .map(testItem -> TestItemTransformSetupService.toTestDetailForPrescriptionDto(testItem, new TestDetailForPrescriptionDto()))
                .collect(Collectors.toList());
    }

    public List<TestDetailForBillingDto> testDetailListForBilling(TestDetailBillingRequestDto testDetailBillingRequestDto) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem qTestItem = QTestItem.testItem;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        BooleanBuilder booleanBuilder1 = new BooleanBuilder();
        BooleanBuilder booleanBuilder2 = new BooleanBuilder();
        BooleanBuilder booleanBuilder3 = new BooleanBuilder();
        if (null != testDetailBillingRequestDto.getLisDepartmentEnums() && !testDetailBillingRequestDto.getLisDepartmentEnums().isEmpty()) {
            for (LisDepartmentEnum lisDepartmentEnum : testDetailBillingRequestDto.getLisDepartmentEnums()) {
                if (lisDepartmentEnum.getValue().equals(Constants.LABORATORY)) {
                    booleanBuilder.or(qTestItem.laboratoryInd.eq(1));
                } else if (lisDepartmentEnum.getValue().equals(Constants.PATHOLOGY)) {
                    booleanBuilder.or(qTestItem.pathologyInd.eq(1));
                } else if (lisDepartmentEnum.getValue().equals(Constants.BLOOD_BANK)) {
                    booleanBuilder.or(qTestItem.bloodBankInd.eq(1));
                }
            }
        }
        if (null != testDetailBillingRequestDto.getIds() && testDetailBillingRequestDto.getIds().size() > 0) {
            booleanBuilder1.and(qTestItem.id.in(testDetailBillingRequestDto.getIds()));
        }

        if (null != testDetailBillingRequestDto.getDepartmentIdList() && testDetailBillingRequestDto.getDepartmentIdList().size() > 0) {
            booleanBuilder3.and(qTestItem.departmentId.in(testDetailBillingRequestDto.getDepartmentIdList()));
        }

        booleanBuilder2.and(qTestItem.enabled.eq(true));
        booleanBuilder.and(booleanBuilder1).and(booleanBuilder2).and(booleanBuilder3);

        return query
                .from(qTestItem)
                .where(booleanBuilder)
                .fetch()
                .stream()
                .map(testItem -> TestItemTransformSetupService.toTestDetailForBillingDto(testItem, new TestDetailForBillingDto()))
                .collect(Collectors.toList());

    }

    @Override
    public boolean isAlreadyItemExistByItemName(String itemName) {
        if (testItemRepository.findByNameEqualsIgnoreCase(itemName).isPresent()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isAlreadyItemExistByItemCode(String itemCode) {
        if (testItemRepository.findByCodeEqualsIgnoreCase(itemCode).isPresent()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isAlreadyItemExistByItemNameAndItemCode(String itemName, String itemCode) {
        if (testItemRepository.findByNameAndCodeEqualsIgnoreCase(itemName, itemCode).isPresent()) {
            return true;
        }
        return false;
    }
}
