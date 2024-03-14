package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.lis.dto.*;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.PatientTestDetailProjection;
import co.egen.somch.lis.projection.QPatientTestDetailProjection;
import co.egen.somch.lis.projection.QResultEntryProjection;
import co.egen.somch.lis.projection.ResultEntryProjection;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import co.egen.somch.lis.utils.Utils;
import com.querydsl.core.types.Predicate;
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
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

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

import static co.egen.somch.lis.service.transform.PatientTestDetailTransformService.patientTestDetailDto;
import static co.egen.somch.lis.service.transform.PatientTestDetailTransformService.toPatientTestDetailDto;
import static co.egen.somch.lis.service.transform.PatientTestTransformService.patientTestDto;
import static co.egen.somch.lis.service.transform.SampleCollectionTransformService.toSampleCollectionDto;
import static co.egen.somch.lis.service.transform.TestItemTransformService.toTestItemDto;
import static co.egen.somch.lis.service.transform.TestSampleContainerSetupTransformService.totoTestSampleContainerDto;

@AllArgsConstructor
@Slf4j
@Service
@org.springframework.transaction.annotation.Transactional
public class PatientTestDetailService {

    private final PatientTestDetailRepository patientTestDetailRepository;
    private final EntityManager entityManager;
    private final RegistrationSupport registrationSupport;
    private final CurrentEmployeeProvider currentEmployeeProvider;

    public void delete(String id) {
        patientTestDetailRepository.deleteById(id);
    }

    public PatientTestDetailDto getByTestItemIdAndPatientTestId(String testItemId, String patientTestId) {
        if (StringUtils.isBlank(testItemId)) {
            throw new UserInformException(String.format("testItemId cannot be empty [%s]", testItemId));
        }
        PatientTestDetail patientTestDetail = patientTestDetailRepository
                .findByTestItemIdAndPatientTestId(testItemId, patientTestId)
                .orElseThrow();
        return toPatientTestDetailDto(patientTestDetail, new PatientTestDetailDto());
    }

    public boolean isUserHasDepartmentAccess(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList,
                                             List<String> departmentIdList) {
        var t = registrationSupport.getEmployeeDepartmentList(resourceWiseAccessEnumList);
        t.forEach(e -> System.out.println(e.getDepartmentId()));
        departmentIdList.forEach(e -> System.out.println(e));
        return
                t.stream().map(EmployeeDepartmentDto::getDepartmentId).anyMatch(e -> !departmentIdList.contains(e));
    }

    public Page<PatientTestDetailDto> searchPatientTestDetailWithPatientTestAndTestItem(PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (patientTestDetailSearchDto == null) {
            throw new UserInformException("patientTestDetailReportDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(),
                patientTestDetailSearchDto.getSize(), Sort.by("createdDate").descending());
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailSearchDto);
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestSample qTestSample = QTestSample.testSample;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

        var patientTestDetailList = query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest).fetchJoin()
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection).fetchJoin()
                .leftJoin(qPatientTestDetail.testSample, qTestSample).fetchJoin()
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();
        List<PatientTestDetailDto> patientTestDetailDtoList = patientTestDetailList.parallelStream().map(patientTestDetail -> {
            var patientTestDetailDto = patientTestDetailDto(patientTestDetail);
            patientTestDetailDto.setPatientTestDto(patientTestDto(patientTestDetail.getPatientTest()));
            patientTestDetailDto.setTestItemDto(toTestItemDto(patientTestDetail.getTestItem()));
            return patientTestDetailDto;
        }).collect(Collectors.toList());

        return new PageImpl<>(patientTestDetailDtoList, pageable, query.fetchCount());
    }

    public Page<PatientTestDetailDto> searchPatientTestDetailWithPatientTestAndTestItemWithoutDepartment(
      PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (patientTestDetailSearchDto == null) {
            throw new UserInformException("patientTestDetailReportDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(),
                patientTestDetailSearchDto.getSize(), Sort.by("createdDate").descending());
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailSearchDto);
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

        var patientTestDetailList = query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest).fetchJoin()
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();
        List<PatientTestDetailDto> patientTestDetailDtoList = patientTestDetailList.parallelStream().map(patientTestDetail -> {
            var patientTestDetailDto = patientTestDetailDto(patientTestDetail);
            patientTestDetailDto.setPatientTestDto(patientTestDto(patientTestDetail.getPatientTest()));
            patientTestDetailDto.setTestItemDto(toTestItemDto(patientTestDetail.getTestItem()));
            return patientTestDetailDto;
        }).collect(Collectors.toList());
        return new PageImpl<>(patientTestDetailDtoList, pageable, query.fetchCount());
    }

    public PatientTestDetailDto searchPatientTestDetailWithPatientTestAndTestItem2(PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (patientTestDetailSearchDto == null) {
            throw new UserInformException("patientTestDetailReportDto cannot be empty!");
        }
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailSearchDto);

        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestSample qTestSample = QTestSample.testSample;

        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

        var patientTestDetail = query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest).fetchJoin()
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection).fetchJoin()
                .leftJoin(qPatientTestDetail.testSample, qTestSample).fetchJoin()
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .fetchOne();

        if (Objects.nonNull(patientTestDetail)) {
            var patientTestDetailDto = patientTestDetailDto(patientTestDetail);
            patientTestDetailDto.setPatientTestDto(patientTestDto(patientTestDetail.getPatientTest()));
            patientTestDetailDto.setTestItemDto(toTestItemDto(patientTestDetail.getTestItem()));
            return patientTestDetailDto;
        }
        return null;
    }

    public Page<PatientTestDetailDto> searchPatientTestDetailWithPatientTestAndTestItemAndSampleCollection(PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (patientTestDetailSearchDto == null) {
            throw new UserInformException("patientTestDetailReportDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(),
                patientTestDetailSearchDto.getSize(), Sort.by("createdDate").descending());
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailSearchDto);
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestSample qTestSample = QTestSample.testSample;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

        var patientTestDetailList = query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest).fetchJoin()
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection).fetchJoin()
                .leftJoin(qPatientTestDetail.testSample, qTestSample).fetchJoin()
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();
        List<PatientTestDetailDto> patientTestDetailDtoList = patientTestDetailList.parallelStream().map(patientTestDetail -> {
            var patientTestDetailDto = patientTestDetailDto(patientTestDetail);
            patientTestDetailDto.setPatientTestDto(patientTestDto(patientTestDetail.getPatientTest()));
            patientTestDetailDto.setTestItemDto(toTestItemDto(patientTestDetail.getTestItem()));
            patientTestDetailDto.setSampleCollectionDto(toSampleCollectionDto(patientTestDetail.getSampleCollection()));
            return patientTestDetailDto;
        }).collect(Collectors.toList());

        return new PageImpl<>(patientTestDetailDtoList, pageable, query.fetchCount());
    }


    public Page<PatientTestDetailDto> searchPatientTestDetailWithPatientTestAndTestItemAndSampleCollectionAndTestSampleContainer(PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (patientTestDetailSearchDto == null) {
            throw new UserInformException("patientTestDetailReportDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(),
                patientTestDetailSearchDto.getSize(), Sort.by("createdDate").descending());
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailSearchDto);
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final QTestSample qTestSample = QTestSample.testSample;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

        var patientTestDetailList = query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest).fetchJoin()
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection).fetchJoin()
                .leftJoin(qPatientTestDetail.testSampleContainer, qTestSampleContainer).fetchJoin()
                .leftJoin(qPatientTestDetail.testSample, qTestSample).fetchJoin()
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();
        List<PatientTestDetailDto> patientTestDetailDtoList = patientTestDetailList.parallelStream().map(patientTestDetail -> {
            var patientTestDetailDto = patientTestDetailDto(patientTestDetail);
            patientTestDetailDto.setPatientTestDto(patientTestDto(patientTestDetail.getPatientTest()));
            patientTestDetailDto.setTestItemDto(toTestItemDto(patientTestDetail.getTestItem()));
            patientTestDetailDto.setTestSampleContainerDto(totoTestSampleContainerDto(patientTestDetail.getTestSampleContainer(), new TestSampleContainerDto()));
            patientTestDetailDto.setSampleCollectionDto(toSampleCollectionDto(patientTestDetail.getSampleCollection()));
            return patientTestDetailDto;
        }).collect(Collectors.toList());

        return new PageImpl<>(patientTestDetailDtoList, pageable, query.fetchCount());
    }

    public Page<PatientTestDetailProjection> searchPatientTestDetailPage(PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (patientTestDetailSearchDto == null) {
            throw new UserInformException("patientTestDetailReportDto cannot be empty!");
        }
        //todo duct_tape
        /*if (isUserHasDepartmentAccess(patientTestDetailSearchDto.getResourceWiseAccessEnumList(),
          patientTestDetailSearchDto.getDepartmentIdList())) {
            throw new IllegalArgumentException("Current user has no right access!");
        }*/
        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(),
                patientTestDetailSearchDto.getSize(), Sort.by("createdDate").descending());
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailSearchDto);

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

        /*List<PatientTestDetail> patientTestDetailList = query.select().fetch();*/

        //todo map it to TestDetailDto
        List<PatientTestDetailProjection> patientTestDetailProjections =
                query.select(new QPatientTestDetailProjection(
                        qPatientTest.id,
                        qPatientTest.patientNcId,
                        qPatientTest.genderId,
                        qPatientTest.genderName,
                        qPatientTest.patientName,
                        qPatientTest.invoiceDate,
                        qPatientTest.invoiceNcId,
                        qPatientTest.invoiceId,
                        qPatientTest.prescriptionNcId,
                        qPatientTest.admissionNcId,
                        qPatientTest.dob,
                        qPatientTestDetail.id,
                        qPatientTestDetail.status,
                        qPatientTestDetail.reportDeliveredAt,
                        qPatientTestDetail.urgentFlag,
                        qPatientTestDetail.interpretation,
                        qPatientTestDetail.comment,
                        qPatientTestDetail.testMethod,
                        qPatientTestDetail.collectedAt,
                        qPatientTestDetail.collectedBy,
                        qPatientTestDetail.preparedAt,
                        qPatientTestDetail.preparedBy,
                        qPatientTestDetail.preparedByName,
                        qPatientTestDetail.verifiedAt,
                        qPatientTestDetail.verifiedBy,
                        qPatientTestDetail.verifiedByName,
                        qPatientTestDetail.finalizedAt,
                        qPatientTestDetail.finalizedBy,
                        qPatientTestDetail.finalizedByName,
                        qPatientTestDetail.canceled,
                        qTestItem.id,
                        qTestItem.code,
                        qTestItem.name,
                        qTestItem.departmentId,
                        qTestItem.departmentName,
                        qTestItem.testSampleId,
                        qTestItem.testSample.sampleName,
                        qTestItem.sampleContainerId,
                        qTestItem.testSampleContainer.sampleContainerName,
                        qTestItem.urgentReportTime,
                        qTestItem.normalReportTime,
                        qTestSample.id,
                        qTestSample.sampleName,
                        qTestSampleContainer.id,
                        qTestSampleContainer.sampleContainerName,
                        qSampleCollection.id,
                        qSampleCollection.barcodeUid
                )).fetch();
        return new PageImpl<>(patientTestDetailProjections, pageable, query.fetchCount());
    }


    //todo no need , use searchPatientTestDetailPage
    public Page<ResultEntryProjection> patientDetailsList(PatientTestDetailSearchDto patientTestDetailSearchDto) {

        if (null == patientTestDetailSearchDto) {
            throw new UserInformException("patientTestDetailSearchDto cannot be empty!");
        }
        //todo duct_tape
        /*if (isUserHasDepartmentAccess(patientTestDetailSearchDto.getResourceWiseAccessEnumList(),
          patientTestDetailSearchDto.getDepartmentIdList())) {
            throw new IllegalArgumentException("Current user does not have access on those resources");
        }*/
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailSearchDto);
        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(), patientTestDetailSearchDto.getSize(),
                Sort.by("createdDate").descending());
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestSample qTestSample = QTestSample.testSample;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;

        final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);
        patientTestDetailJPAQuery
                .from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest)
                .leftJoin(qPatientTestDetail.testSample, qTestSample)
                .leftJoin(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<ResultEntryProjection> resultEntryProjectionList =
                patientTestDetailJPAQuery.select(new QResultEntryProjection(
                        qPatientTest.id,
                        qPatientTest.patientNcId,
                        qPatientTest.patientName,
                        qPatientTest.admissionNcId,
                        qPatientTest.invoiceNcId,
                        qPatientTestDetail.prescriptionNcId,
                        qPatientTestDetail.id,
                        qPatientTestDetail.status,
                        qPatientTestDetail.reportNcId,
                        qPatientTestDetail.canceled,
                        qTestItem.id,
                        qTestItem.name,
                        qTestItem.departmentName,
                        qTestItem.departmentId,
                        qTestItem.reportGroup,
                        qSampleCollection.id,
                        qSampleCollection.barcodeUid,
                        qTestItem.reportTemplateEnumKey,
                        qPatientTestDetail.createdDate.stringValue(),
                        qPatientTest.wardId,
                        qPatientTest.wardName,
                        qPatientTest.bedId,
                        qPatientTest.bedName
                )).fetch();
        return new PageImpl<>(resultEntryProjectionList, pageable, patientTestDetailJPAQuery.fetchCount());

    }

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
                    .barcodeUid(patientTestDetailProjection.getSampleCollectionBarcodeUid())
                    .age(Utils.getAge(patientTestDetailProjection.getPatientTestDob()))
                    .gender(patientTestDetailProjection.getPatientTestGenderName())
                    .specimen(patientTestDetailProjection.getTestSampleSampleName())
                    .patientId(patientTestDetailProjection.getPatientTestPatientNcId())
                    .build();
            String testNames = StringUtils.EMPTY;
            for (PatientTestDetailProjection patientTestDetailProjection1 : patientTestDetailProjections) {
                if (patientTestDetailProjection.getTestItemDepartmentId().equals(patientTestDetailProjection1.getTestItemDepartmentId()) &&
                        patientTestDetailProjection.getTestSampleId().equals(patientTestDetailProjection1.getTestSampleId()) &&
                        patientTestDetailProjection.getTestItemSampleContainerId().equals(patientTestDetailProjection1.getTestItemSampleContainerId())) {
                    testNames += StringUtils.isNotBlank(patientTestDetailProjection1.getTestItemCode())
                            ? patientTestDetailProjection1.getTestItemCode() + ", " : patientTestDetailProjection1.getTestItemName() + ", ";

                }
            }
            if ((StringUtils.isNotBlank(testNames) && testNames.length() > 2)
                    && testNames.substring(testNames.length() - 2).equals(", ")) {
                testNames = testNames.substring(0, testNames.length() - 2);
            }
            sampleCollectionBarcodeDto.setTestShortNameList(testNames);
            barcodeList.add(sampleCollectionBarcodeDto);
        }
        Map<String, Object> params = new HashMap<>();
        params.put("barcodeList", barcodeList);
        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params,
                new JRBeanCollectionDataSource(Collections.singleton(barcodeList)));
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }


    public boolean updatePrint(String patientTestDetailId) {
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(patientTestDetailId)
                .orElseThrow(() -> new UserInformException("Patient test detail couldn't found " + patientTestDetailId));
        patientTestDetail.setPrintedAt(LocalDateTime.now());
//        patientTestDetail.setPrintedBy()
        patientTestDetail.setPrintedCount(null != patientTestDetail.getPrintedCount() ? patientTestDetail.getPrintedCount() + 1 : 1);
//        patientTestDetail.setStatus(PathologyStatusEnum.REPORT_PRINTED);
        patientTestDetailRepository.save(patientTestDetail);

        return true;
    }

    public String updateForSampleReceive(String patientTestDetailId) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

        var patientTestDetail = query.from(qPatientTestDetail)
                .where(qPatientTestDetail.canceled.eq(false).and(qPatientTestDetail.id.eq(patientTestDetailId)))
                .fetchFirst();

        if (Objects.nonNull(patientTestDetail)) {
            patientTestDetail.setReceivedBy(currentEmployeeProvider.getCurrentEmployee().getId());
            patientTestDetail.setReceivedAt(LocalDateTime.now());
            patientTestDetail.setStatus(PathologyStatusEnum.SAMPLE_RECEIVED);
            patientTestDetailRepository.save(patientTestDetail);
        }
        return StatusEnum.SAMPLE_RECEIVED.getValue();
    }

    public Page<PatientTestDetailDto> patientTestDetailForEhr(PatientTestDetailSearchDto patientTestDetailSearchDto) {

        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(),
                patientTestDetailSearchDto.getSize(), Sort.by("createdDate").descending());
        Predicate predicate = PatientTestDetailPredicate.patientTestDetailForEhrPredicate(patientTestDetailSearchDto);

        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
//        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;

        final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);
        var patientTestDetailList = patientTestDetailJPAQuery
                .from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest).fetchJoin()
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();

        List<PatientTestDetailDto> patientTestDetailDtoList = new ArrayList<>();

        if (!CollectionUtils.isEmpty(patientTestDetailList)) {
            patientTestDetailDtoList = patientTestDetailList
                    .stream()
                    .map(patientTestDetail -> patientTestDetailDto(patientTestDetail))
                    .collect(Collectors.toList());
        }
        return new PageImpl<>(patientTestDetailDtoList, pageable, patientTestDetailJPAQuery.fetchCount());
    }

    public Page<PatientTestDetailDto> patientTestDetailWithTestItemAndTestDetailResult(PatientTestDetailSearchDto patientTestDetailSearchDto) {
        Pageable pageable = PageRequest.of(patientTestDetailSearchDto.getPage(),
                patientTestDetailSearchDto.getSize(), Sort.by("createdDate").descending());
        Predicate predicate = PatientTestDetailPredicate.patientTestDetailWithTestAndTestResultPredicate(patientTestDetailSearchDto);
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);
        var patientTestDetailList = patientTestDetailJPAQuery
                .from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest).fetchJoin()
                .leftJoin(qPatientTestDetail.patientTestResultList, qPatientTestResult).fetchJoin()
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();
        List<PatientTestDetailDto> patientTestDetailDtoList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(patientTestDetailList)) {
            patientTestDetailDtoList = patientTestDetailList
                    .stream()
                    .map(PatientTestDetailTransformService::patientTestDetailDtoWithPatientTestResultDtoList)
                    .collect(Collectors.toList());
        }
        return new PageImpl<>(patientTestDetailDtoList, pageable, patientTestDetailJPAQuery.fetchCount());

    }
}
