package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.EmployeeDepartmentDto;
import co.egen.somch.lis.dto.PatientDetailsSearchDto;
import co.egen.somch.lis.dto.PatientDetailsSearchRadiologyDto;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.PatientTestDetailReportDto;
import co.egen.somch.lis.dto.SampleCollectionBarcodeDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QAnalyzer;
import co.egen.somch.lis.entity.QAnalyzerAttribute;
import co.egen.somch.lis.entity.QAnalyzerAttributeAligning;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestItemAttribute;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.entity.QTestSampleContainer;
import co.egen.somch.lis.enums.DepartmentCategoryEnum;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.projection.PatientTestDetailProjection;
import co.egen.somch.lis.projection.QPatientTestDetailProjection;
import co.egen.somch.lis.projection.QResultDataForRadiologyReportProjection;
import co.egen.somch.lis.projection.QResultEntryProjection;
import co.egen.somch.lis.projection.ResultDataForRadiologyReportProjection;
import co.egen.somch.lis.projection.ResultEntryProjection;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import co.egen.somch.lis.utils.Utils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@AllArgsConstructor
@Slf4j
@Service
public class PatientTestDetailServiceImpl implements PatientTestDetailService {

    private final PatientTestDetailRepository patientTestDetailRepository;
    private final EntityManager entityManager;

    private final RegistrationSupport registrationSupport;

    @Override
    public PatientTestDetailDto save(PatientTestDetailDto patientTestDetailDto) {
        return null;
    }

    @Override
    public PatientTestDetailDto update(PatientTestDetailDto patientTestDetailDto) {
        return null;
    }

    @Override
    public void delete(String id) {
        patientTestDetailRepository.deleteById(id);
    }

    @Override
    public PatientTestDetailProjection getById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new NotFoundException(String.format("patientId cannot be empty [%s]", id));
        }


        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestDetail.id.eq(id));


        final QTestSample qTestSample = QTestSample.testSample;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientTestDetail.class));
        query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testSample, qTestSample)
                .leftJoin(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
                .leftJoin(qPatientTestDetail.testSampleContainer, qTestSampleContainer)
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest)
                .where(booleanBuilder);


        return query.select(new QPatientTestDetailProjection(
                qPatientTestDetail.id,
                qPatientTest.id,
                qPatientTest.invoiceNcId,
                qPatientTest.invoiceId,
                qPatientTest.prescriptionNcId,
                qPatientTest.admissionNcId,
                qPatientTest.dob,
                qTestItem.name,
                qTestItem.id,
                qTestItem.departmentName,
                qTestItem.departmentId,
                qTestItem.testSample.sampleName,
                qTestItem.testSample.id,
                qTestItem.testSampleContainer.sampleContainerName,
                qTestItem.testSampleContainer.id,
                qPatientTestDetail.status,
                qPatientTest.genderName,
                qPatientTest.patientNcId,
                qPatientTest.patientName,
                qPatientTest.invoiceDate,
                qPatientTestDetail.receivedAt,
                qPatientTestDetail.finalizedAt,
                qPatientTestDetail.urgentFlag,
                qTestItem.urgentReportTime,
                qTestItem.normalReportTime,
                qSampleCollection.barcodeUid,
                qSampleCollection.id,
                qTestItem.code,
                qPatientTestDetail.collectedAt,
                qPatientTestDetail.collectedBy,
                qPatientTestDetail.interpretation,
                qPatientTestDetail.comment,
                qPatientTestDetail.comment,
                qPatientTestDetail.finalizedBy,
                qPatientTestDetail.verifiedBy,
                qPatientTestDetail.preparedBy,
                qPatientTestDetail.preparedAt,
                qPatientTestDetail.verifiedAt,
                qPatientTestDetail.canceled
        )).fetchFirst();
    }

    @Override
    public PatientTestDetailDto getByTestItemIdAndPatientTestId(String testItemId, String patientTestId) {
        if (StringUtils.isBlank(testItemId)) {
            throw new NotFoundException(String.format("testItemId cannot be empty [%s]", testItemId));
        }
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findByTestItemIdAndPatientTestId(testItemId, patientTestId).orElseThrow();
        return PatientTestDetailTransformService.toPatientTestDetailDto(patientTestDetail, new PatientTestDetailDto());
    }

    public boolean isUserHasDepartmentAccess(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList, List<String> departmentList) {
        List<String> departments = registrationSupport.getEmployeeDepartmentList(resourceWiseAccessEnumList)
                .stream().map(EmployeeDepartmentDto::getDepartmentName).collect(Collectors.toList());
        List<String> differences = departmentList.stream()
                .filter(element -> !departments.contains(element))
                .collect(Collectors.toList());
        if (differences.size() > 0)
            return true;
        return false;
    }

    @Override
    public Page<PatientTestDetailProjection> searchPatientTestDetailPage(PatientTestDetailReportDto patientTestDetailReportDto) {
        if (patientTestDetailReportDto == null) {
            throw new NotFoundException("patientTestDetailReportDto cannot be empty!");
        }
        if (isUserHasDepartmentAccess(patientTestDetailReportDto.getResourceWiseAccessEnumList(), patientTestDetailReportDto.getDepartmentList())) {
            throw new IllegalArgumentException("Current user has no right access!");
        }

        Pageable pageable = PageRequest.of(patientTestDetailReportDto.getPage(), patientTestDetailReportDto.getSize(), Sort.by("id").descending());
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailReportDto);

        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestSample qTestSample = QTestSample.testSample;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
        query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testSample, qTestSample)
                .leftJoin(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
                .leftJoin(qPatientTestDetail.testSampleContainer, qTestSampleContainer)
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest)
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<PatientTestDetailProjection> patientTestDetailProjections =
                query.select(new QPatientTestDetailProjection(
                        qPatientTestDetail.id,
                        qPatientTest.id,
                        qPatientTest.invoiceNcId,
                        qPatientTest.invoiceId,
                        qPatientTest.prescriptionNcId,
                        qPatientTest.admissionNcId,
                        qPatientTest.dob,
                        qTestItem.name,
                        qTestItem.id,
                        qTestItem.departmentName,
                        qTestItem.departmentId,
                        qTestItem.testSample.sampleName,
                        qTestItem.testSample.id,
                        qTestItem.testSampleContainer.sampleContainerName,
                        qTestItem.testSampleContainer.id,
                        qPatientTestDetail.status,
                        qPatientTest.patientNcId,
                        qPatientTest.genderName,
                        qPatientTest.patientName,
                        qPatientTest.invoiceDate,
                        qPatientTestDetail.reportDeliveredAt,
                        qPatientTestDetail.finalizedAt,
                        qPatientTestDetail.urgentFlag,
                        qTestItem.urgentReportTime,
                        qTestItem.normalReportTime,
                        qSampleCollection.barcodeUid,
                        qSampleCollection.id,
                        qTestItem.code,
                        qPatientTestDetail.collectedAt,
                        qPatientTestDetail.collectedBy,
                        qPatientTestDetail.interpretation,
                        qPatientTestDetail.comment,
                        qPatientTestDetail.comment,
                        qPatientTestDetail.finalizedBy,
                        qPatientTestDetail.verifiedBy,
                        qPatientTestDetail.preparedBy,
                        qPatientTestDetail.preparedAt,
                        qPatientTestDetail.verifiedAt,
                        qPatientTestDetail.canceled
                )).fetch();
        return new PageImpl<>(patientTestDetailProjections, pageable, query.fetchCount());
    }

    @Override
    public Page<ResultEntryProjection> patientDetailsList(PatientDetailsSearchDto patientDetailsSearchDto) {

        if (null == patientDetailsSearchDto) {
            throw new NotFoundException("patientTestDetailDto cannot be empty!");
        }
        if (isUserHasDepartmentAccess(patientDetailsSearchDto.getResourceWiseAccessEnumList(), patientDetailsSearchDto.getDepartmentList())) {
            throw new IllegalArgumentException("Current user has no right access!");
        }

        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientDetailsSearchDto);
        Pageable pageable = PageRequest.of(patientDetailsSearchDto.getPage(), patientDetailsSearchDto.getSize(),
                Sort.by("createdDate").descending());
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
        final QAnalyzer qAnalyzer = QAnalyzer.analyzer;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
        final QAnalyzerAttribute qAnalyzerAttribute = QAnalyzerAttribute.analyzerAttribute;

        final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);
        patientTestDetailJPAQuery.from(qPatientTestDetail)
                .leftJoin(qPatientTest).on(qPatientTestDetail.patientTest.id.eq(qPatientTest.id))
                .leftJoin(qTestItem).on(qPatientTestDetail.testItemId.eq(qTestItem.id))
                .leftJoin(qSampleCollection).on(qPatientTestDetail.sampleCollectionId.eq(qSampleCollection.id))
                .leftJoin(qTestItemAttribute).on(qTestItem.id.eq(qTestItemAttribute.testItemId))
                .leftJoin(qAnalyzerAttributeAligning).on(qAnalyzerAttributeAligning.testItemAttributeId.eq(qTestItemAttribute.id))
                .leftJoin(qAnalyzerAttribute).on(qAnalyzerAttributeAligning.analyzerAttributeId.eq(qAnalyzerAttribute.id))
                .leftJoin(qAnalyzer).on(qAnalyzerAttribute.analyzer.id.eq(qAnalyzer.id))
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<ResultEntryProjection> resultEntryProjectionList =
                patientTestDetailJPAQuery.select(new QResultEntryProjection(
                        qPatientTestDetail.id,
                        qPatientTest.patientNcId,
                        qPatientTest.patientName,
                        qPatientTest.admissionNcId,
                        qPatientTest.invoiceNcId,
                        qTestItem.name,
                        qTestItem.departmentName,
                        qAnalyzer.analyzerName,
                        qPatientTest.prescriptionNcId,
                        qPatientTestDetail.status,
                        qPatientTestDetail.generateType,
                        qTestItem.departmentId,
                        qPatientTestDetail.reportUUID,
                        qTestItem.reportGroup,
                        qSampleCollection.barcodeUid,
                        qPatientTestDetail.departmentInd,
                        qPatientTestDetail.canceled
                )).fetch();
        return new PageImpl<>(resultEntryProjectionList, pageable, patientTestDetailJPAQuery.fetchCount());

    }

    @Override
    public Page<ResultDataForRadiologyReportProjection> patientDetailsListForRadiology(PatientDetailsSearchRadiologyDto patientDetailsSearchRadiologyDto, Pageable pageable) {
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetailRadiology(patientDetailsSearchRadiologyDto);

        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
        final QAnalyzer qAnalyzer = QAnalyzer.analyzer;

        final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);
        patientTestDetailJPAQuery.from(qPatientTestDetail)
                .leftJoin(qPatientTest).on(qPatientTestDetail.patientTest.id.eq(qPatientTest.id))
                .leftJoin(qTestItem).on(qPatientTestDetail.testItemId.eq(qTestItem.id))
                .leftJoin(qAnalyzerAttributeAligning).on(qPatientTestDetail.testItemId.eq(qTestItem.id))
                .leftJoin(qAnalyzer).on(qAnalyzerAttributeAligning.analyzerAttribute.analyzer.id.eq(qAnalyzer.id))
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<ResultDataForRadiologyReportProjection> resultEntryProjectionList =
                patientTestDetailJPAQuery.select(new QResultDataForRadiologyReportProjection(
                        qPatientTestDetail.id,
                        qPatientTest.patientId,
                        qPatientTest.patientName,
                        qPatientTest.admissionId,
                        qPatientTest.invoiceNcId,
                        qTestItem.name,
                        qTestItem.departmentName,
                        qAnalyzer.analyzerName,
                        qPatientTest.prescriptionNcId,
                        qPatientTestDetail.status,
                        qPatientTest.admissionNcId,
                        qPatientTest.contactNo,
                        qPatientTest.invoiceNcId,
                        qPatientTest.patientNcId,
                        qPatientTestDetail.printedAt,
                        qPatientTestDetail.reportUUID,
                        qPatientTest.invoiceDate
                )).fetch();
        resultEntryProjectionList.forEach(resultDataForRadiologyReportProjection -> {
            resultDataForRadiologyReportProjection.setDepartmentType(DepartmentCategoryEnum.PATHOLOGY.getValue());
        });
        return new PageImpl<>(resultEntryProjectionList, pageable, patientTestDetailJPAQuery.fetchCount());
    }

    @Override
    public byte[] generateBarcodeLabel(List<PatientTestDetailProjection> patientTestDetailProjections) throws JRException {
        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/pathology_barcode.jrxml");
        if (Objects.isNull(reportFile)) {
            return new byte[0];
        }
        var patientTestDetailUnique = patientTestDetailProjections.stream().filter(
                Utils.distinctByKeys(PatientTestDetailProjection::getSampleCollectionId)).collect(Collectors.toList());

        List<SampleCollectionBarcodeDto> barcodeList = new ArrayList<>();

        for (PatientTestDetailProjection patientTestDetailProjection : patientTestDetailUnique) {
            SampleCollectionBarcodeDto sampleCollectionBarcodeDto = SampleCollectionBarcodeDto.builder()
                    .barcodeUid(patientTestDetailProjection.getBarcode())
                    .age(Utils.getAge(patientTestDetailProjection.getDob()))
                    .gender(patientTestDetailProjection.getGender())
                    .specimen(patientTestDetailProjection.getSpecimen())
                    .patientId(patientTestDetailProjection.getPatientId())
                    .build();
            String testNames = StringUtils.EMPTY;
            for (PatientTestDetailProjection patientTestDetailProjection1 : patientTestDetailProjections) {
                if (patientTestDetailProjection.getDepartmentId().equals(patientTestDetailProjection1.getDepartmentId()) &&
                        patientTestDetailProjection.getTestSampleId().equals(patientTestDetailProjection1.getTestSampleId()) &&
                        patientTestDetailProjection.getContainerId().equals(patientTestDetailProjection1.getContainerId())) {
                    testNames += StringUtils.isNotBlank(patientTestDetailProjection1.getTestItemCode()) ? patientTestDetailProjection1.getTestItemCode() + ", " : patientTestDetailProjection1.getTestName() + ", ";

                }
            }
            if ((StringUtils.isNotBlank(testNames) && testNames.length() > 2) && testNames.substring(testNames.length() - 2).equals(", ")) {
                testNames = testNames.substring(0, testNames.length() - 2);
            }
            sampleCollectionBarcodeDto.setTestShortNameList(testNames);
            barcodeList.add(sampleCollectionBarcodeDto);
        }
        Map<String, Object> params = new HashMap<>();
        params.put("barcodeList", barcodeList);

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(barcodeList)));

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    @Override
    public boolean updatePrint(String patientTestDetailId) {
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(patientTestDetailId).orElseThrow(() -> new NotFoundException("Patient test detail couldn't found " + patientTestDetailId));
        patientTestDetail.setPrintedAt(LocalDateTime.now());
//        patientTestDetail.setPrintedBy()
        patientTestDetail.setPrintedCount(null != patientTestDetail.getPrintedCount() ? patientTestDetail.getPrintedCount() + 1 : 1);
        patientTestDetail.setStatus(PathologyStatusEnum.REPORT_PRINTED.getValue());
        patientTestDetailRepository.save(patientTestDetail);

        return true;
    }
}
