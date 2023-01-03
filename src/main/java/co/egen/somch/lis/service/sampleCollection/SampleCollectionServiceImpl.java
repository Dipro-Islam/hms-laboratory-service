package co.egen.somch.lis.service.sampleCollection;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.entity.QTestSampleContainer;
import co.egen.somch.lis.entity.SampleCollection;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.PatientTestDetailForResultProjection;
import co.egen.somch.lis.projection.PatientTestDetailProjection;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.repository.SampleCollectionRepository;
import co.egen.somch.lis.service.patientTest.PatientTestService;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.predicate.SampleCollectionPredicate;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import co.egen.somch.lis.service.transform.SampleCollectionTransformService;
import co.egen.somch.lis.utils.Utils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@AllArgsConstructor
@Slf4j
@Service
public class SampleCollectionServiceImpl implements SampleCollectionService {

    private final SampleCollectionRepository sampleCollectionRepository;
    private final EntityManager entityManager;
    private final PatientTestDetailRepository patientTestDetailRepository;
    private final CurrentEmployeeProvider currentEmployeeProvider;
    private final PatientTestService patientTestService;
    private final PatientTestResultRepository patientTestResultRepository;

    @Override
    public SampleCollectionDto save(SampleCollectionDto sampleCollectionDto) {
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(),
                sampleCollectionRepository.save(SampleCollectionTransformService.toSampleCollection(
                  new SampleCollection(), sampleCollectionDto)));
    }

    @Transactional
    @Override
    public String save(List<PatientTestDetailProjection> patientTestDetailProjections) {
        List<SampleCollection> sampleCollection = SampleCollectionTransformService.toSampleCollectionList(
          new ArrayList<>(), patientTestDetailProjections);
        var sampleCollections = sampleCollection.stream().filter(
                Utils.distinctByKeys(SampleCollection::getDepartmentId, SampleCollection::getSampleId,
                  SampleCollection::getSampleContainerId)).collect(Collectors.toList());
        List<SampleCollection> sampleCollectionList = new ArrayList<>();
        for (SampleCollection sampleCollection1 : sampleCollections) {
            Predicate sampleCollectionPredicate = SampleCollectionPredicate
              .searchSampleCollectionByDepartmentIdAndSampleIdAndSampleContainerIdAndInvoiceId(sampleCollection1);
            Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findOne(sampleCollectionPredicate);

            if (sampleCollectionOptional.isPresent()) {
                sampleCollectionList.add(sampleCollectionOptional.get());
            } else {
                sampleCollection1.setBarcodeUid(barcodeGenerator());
                log.info("barcode for sample collection {}", sampleCollection1.getBarcodeUid());
                sampleCollectionList.add(sampleCollectionRepository.save(sampleCollection1));
            }
        }
        List<String> ids = new ArrayList<>();
        patientTestDetailProjections.forEach((e) -> ids.add(e.getId()));
        Predicate predicate = PatientTestDetailPredicate.getPatientTestDetail(ids);

        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        List<PatientTestDetail> patientTestDetails = query.from(qPatientTestDetail)
                .where(predicate)
                .orderBy(qPatientTestDetail.id.asc())
                .fetch();

        for (int i = 0; i < patientTestDetails.size(); i++) {
            if (Objects.equals(patientTestDetails.get(i).getStatus(), PathologyStatusEnum.PENDING.getValue())) {
                for (int j = 0; j < sampleCollectionList.size(); j++) {
                    if (patientTestDetailProjections.get(i).getDepartmentId().equalsIgnoreCase(sampleCollectionList.get(j).getDepartmentId())
                            && patientTestDetailProjections.get(i).getTestSampleId().equalsIgnoreCase(sampleCollectionList.get(j).getSampleId())
                            && patientTestDetailProjections.get(i).getContainerId().equalsIgnoreCase(sampleCollectionList.get(j).getSampleContainerId())) {
                        patientTestDetails.get(i).setSampleCollection(new SampleCollection().setId(sampleCollectionList.get(j).getId()));
                        patientTestDetails.get(i).setStatus(PathologyStatusEnum.SAMPLE_COLLECTION.getValue());
                        patientTestDetails.get(i).setDepartmentId(patientTestDetailProjections.get(i).getDepartmentId());
                        patientTestDetails.get(i).setTestSample(new TestSample().setId(patientTestDetailProjections.get(i).getTestSampleId()));
                        patientTestDetails.get(i).setTestSampleContainer(new TestSampleContainer().setId(patientTestDetailProjections.get(i).getContainerId()));
                        patientTestDetails.get(i).setCollectedAt(LocalDateTime.now());
                        patientTestDetails.get(i).setCollectedBy(currentEmployeeProvider.getCurrentEmployee().getId());
                        patientTestDetails.get(i).setCanceled(0);
                        if (Objects.nonNull(patientTestDetails.get(i).getCollectedCount())) {
                            patientTestDetails.get(i).setCollectedCount(patientTestDetails.get(i).getCollectedCount() + 1);
                        } else {
                            patientTestDetails.get(i).setCollectedCount(1);
                        }
                    }
                }
            }
        }

        patientTestDetails = patientTestDetailRepository.saveAll(patientTestDetails);
        for (PatientTestDetail patientTestDetail : patientTestDetails) {
            if (Objects.equals(patientTestDetail.getStatus(), PathologyStatusEnum.SAMPLE_COLLECTION.getValue())) {
                List<PatientTestResult> patientTestResults = PatientTestResultTransformService
                  .toPatientTestResultList(new ArrayList<PatientTestResult>(),
                          this.concatenationTestReferenceValueForSameItemAttribute(patientTestService.searchPatientTestForTestResult(patientTestDetail.getPatientTestId(), patientTestDetail.getTestItemId())));
                if (patientTestResults.size() > 0)
                    patientTestResultRepository.saveAll(patientTestResults);

            }
        }
        patientTestService.generatingUUIDForSameDepartmentReports(patientTestDetails.get(0).getPatientTestId());
        return StatusEnum.SAVE_SUCCESSFULLY.getValue();
    }

    public List<PatientTestDetailForResultProjection> concatenationTestReferenceValueForSameItemAttribute(List<PatientTestDetailForResultProjection> patientTestDetailForResultProjectionList) {

        if(patientTestDetailForResultProjectionList!=null && patientTestDetailForResultProjectionList.size()==1) {
            return patientTestDetailForResultProjectionList;
        } else if (Objects.isNull(patientTestDetailForResultProjectionList)) {
            return null;
        }

        PatientTestDetailForResultProjection patientTestDetailForResultProjection = null;
        List<PatientTestDetailForResultProjection> patientTestDetailForResultProjectionList1 = new ArrayList<>();

        for (int i = 0; i < patientTestDetailForResultProjectionList.size() - 1; i++) {
            if(patientTestDetailForResultProjectionList.get(i).getTestItemAttributeId().equals(patientTestDetailForResultProjectionList.get(i + 1).getTestItemAttributeId())) {
                if(Objects.isNull(patientTestDetailForResultProjection)) {
                    patientTestDetailForResultProjection = patientTestDetailForResultProjectionList.get(i);
                    patientTestDetailForResultProjection.setNormalRange(patientTestDetailForResultProjection.getGender() +": " +patientTestDetailForResultProjection.getNormalRange());
                }
                patientTestDetailForResultProjection.setNormalRange(
                        patientTestDetailForResultProjection.getNormalRange() + ", " + patientTestDetailForResultProjectionList.get(i + 1).getGender() +": " + patientTestDetailForResultProjectionList.get(i + 1).getNormalRange());

            } else if(Objects.nonNull(patientTestDetailForResultProjection) && patientTestDetailForResultProjectionList.size()== i + 1) {
                patientTestDetailForResultProjectionList1.add(patientTestDetailForResultProjection);
                patientTestDetailForResultProjection = null;
            } else {
                if(Objects.nonNull(patientTestDetailForResultProjection)) {
                    patientTestDetailForResultProjectionList1.add(patientTestDetailForResultProjection);
                    patientTestDetailForResultProjection = null;
                } else {
                    patientTestDetailForResultProjectionList1.add(patientTestDetailForResultProjectionList.get(i));
                }
            }
        }
        return patientTestDetailForResultProjectionList1;
    }

    @Override
    public SampleCollectionDto update(SampleCollectionDto sampleCollectionDto) {
        Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findById(sampleCollectionDto.getId());
        if (sampleCollectionOptional.isEmpty()) {
            throw new NotFoundException(String.format("Sample Collection is not found with id [%s]", sampleCollectionDto.getId()));
        }
        AtomicReference<SampleCollection> sampleCollectionAtomicReference = new AtomicReference<>();
        sampleCollectionOptional.ifPresent(analyzer -> {
            sampleCollectionAtomicReference.set(sampleCollectionRepository.save(SampleCollectionTransformService
              .toSampleCollection(sampleCollectionOptional.get(), sampleCollectionDto)));
        });
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(), sampleCollectionAtomicReference.get());
    }

    @Override
    public void delete(String id) {
        sampleCollectionRepository.deleteById(id);
    }

    @Override
    public SampleCollectionDto getById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("sample collection Id cannot be empty [%s]", id));
        }
        Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findById(id);
        if (sampleCollectionOptional.isEmpty()) {
            throw new NotFoundException(String.format("sample collection is not found with id [%s]", id));
        }
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(), sampleCollectionOptional.get());
    }

    @Override
    public String sampleCollectionReceivedByBarcode(String barcode) {
        if (StringUtils.isBlank(barcode)) {
            throw new IllegalArgumentException("Barcode should not be empty");
        }
        SampleCollection sampleCollection = sampleCollectionRepository.findByBarcodeUid(barcode);
        if (Objects.nonNull(sampleCollection)) {
            List<PatientTestDetail> patientTestDetails = patientTestDetailRepository.findBySampleCollectionId(sampleCollection.getId());

            List<PatientTestDetail> patientTestDetailsWithoutCancel = patientTestDetails.stream()
                    .filter(patientTestDetail -> null !=  patientTestDetail.getCanceled()
                      && patientTestDetail.getCanceled()!=1).collect(Collectors.toList());

            List<PatientTestDetail> patientTestDetailsCancelList = patientTestDetails.stream()
                    .filter(patientTestDetail -> null != patientTestDetail.getCanceled()
                      && patientTestDetail.getCanceled()==1).collect(Collectors.toList());

            if (patientTestDetailsWithoutCancel.size() > 0) {
                patientTestDetailsWithoutCancel.forEach(patientTestDetail -> {
                    patientTestDetail.setReceivedBy(currentEmployeeProvider.getCurrentEmployee().getId());
                    patientTestDetail.setReceivedAt(LocalDateTime.now());
                    patientTestDetail.setStatus(PathologyStatusEnum.SAMPLE_RECEIVED.getValue());
                });
                patientTestDetailRepository.saveAll(patientTestDetailsWithoutCancel);
                return StatusEnum.SAMPLE_RECEIVED.getValue();
            } else if (patientTestDetailsCancelList.size()>0){
                return StatusEnum.THIS_ITEM_IS_CANCELED.getValue();
            }
        }
        return StatusEnum.ONLY_LAB_ID_IS_WORKING_HERE.getValue();
    }

    @Transactional
    @Override
    public String sampleRecollect(String patientDetailsId) {
        if (StringUtils.isBlank(patientDetailsId)) {
            throw new IllegalArgumentException("patientDetailsId should not be empty!");
        }
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(patientDetailsId)
                .orElseThrow(() -> new NotFoundException(String.format("Patient details is not found with id: [%s]", patientDetailsId)));
        List<PatientTestResult> patientTestResultList = patientTestResultRepository.findPatientTestResultByPatientTestDetailId(patientDetailsId)
                .orElseThrow(() -> new NotFoundException(String.format("patientTestResultList is not found with id: [%s]", patientDetailsId)));
        if (patientTestResultList.size() > 0) {
            patientTestResultRepository.deleteAll(patientTestResultList);
        }
        patientTestDetail.setStatus(0);
        patientTestDetailRepository.save(patientTestDetail);
        return StatusEnum.SAMPLE_RECOLLECT.getValue();
    }

    @Override
    public Page<SampleCollectionDto> searchSampleCollectionPage(SampleCollectionDto sampleCollectionDto) {
        if (sampleCollectionDto == null) {
            throw new NotFoundException("sampleCollectionDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(sampleCollectionDto.getOffset(),
          sampleCollectionDto.getSize(), Sort.by("id").descending());
        Predicate predicate = SampleCollectionPredicate.searchSampleCollection(sampleCollectionDto);

        final QTestSample qTestSample = QTestSample.testSample;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final JPAQuery<SampleCollection> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(SampleCollection.class));
        query.from(qSampleCollection)
                .leftJoin(qSampleCollection.testSample, qTestSample)
                .leftJoin(qTestSampleContainer)
                .where(predicate)
                .orderBy(qSampleCollection.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return null;
    }

    public String barcodeGenerator() {
        LocalDate localDate = LocalDate.now();
        String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
        String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
        String date = localDate.format(DateTimeFormatter.ofPattern("dd"));
        String millis = String.valueOf((System.currentTimeMillis() % 1000));
        String barcodeValue = "S" +"1"+ year + month + date;
        var sampleCollectionDb = this.getFirstBarcodeByBarcodeUid(barcodeValue + millis);
        String barcodeAuto;
        if (null != sampleCollectionDb) {
            barcodeAuto = barcodeValue + String.valueOf((System.currentTimeMillis() % 1000));
        } else {
            barcodeAuto = barcodeValue + millis;
        }
        return barcodeAuto;
    }

    private SampleCollection getFirstBarcodeByBarcodeUid(String barcodeValue) {
        synchronized (this) {
            final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
            final JPAQuery<SampleCollection> query = new JPAQuery<>(entityManager);

            return query.from(qSampleCollection)
                    .where( qSampleCollection.barcodeUid.like("%" + barcodeValue + "%") )
                    .orderBy(qSampleCollection.id.desc())
                    .fetchFirst();
        }
    }

}
