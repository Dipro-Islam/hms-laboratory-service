package co.egen.somch.lis.service.sampleCollection;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.*;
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
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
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
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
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

  /*@Override
  public SampleCollectionDto save(SampleCollectionDto sampleCollectionDto) {
    return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(),
      sampleCollectionRepository.save(SampleCollectionTransformService.toSampleCollection(
        new SampleCollection(), sampleCollectionDto)));
  }*/


  public SampleCollection alreadySavedSampleCollectForPatientTestDetail(
    PatientTestDetailProjection patientTestDetailProjection, int index, List<SampleCollection> sampleCollectionList){
    for(int j=0;j<sampleCollectionList.size();j++){
      if(Objects.nonNull(patientTestDetailProjection.getTestItemDepartmentId()) &&
        patientTestDetailProjection.getTestItemDepartmentId().equals(sampleCollectionList.get(j).getDepartmentId()) &&
        Objects.nonNull(patientTestDetailProjection.getTestItemTestSampleId()) &&
        patientTestDetailProjection.getTestItemTestSampleId().equals(sampleCollectionList.get(j).getTestSample().getId()) &&
        Objects.nonNull(patientTestDetailProjection.getTestItemSampleContainerId()) &&
        patientTestDetailProjection.getTestItemSampleContainerId().equals(sampleCollectionList.get(j).getTestSampleContainer().getId())) {
        return sampleCollectionList.get(j);
      }
    }
    return null;
  }

  @Transactional
  public String save1(List<PatientTestDetailProjection> patientTestDetailProjectionList) {
    List<SampleCollection> proxySampleCollectionList = new ArrayList<>();
    for (int i = 0; i < patientTestDetailProjectionList.size(); i++) {
      if (Objects.nonNull(patientTestDetailProjectionList.get(i).getSampleCollectionId())) {
        //already have SampleCollectionId in patientTestDetail,so now in update mode
        continue;
      }
      SampleCollection sampleCollectionSimilar = alreadySavedSampleCollectForPatientTestDetail(
        patientTestDetailProjectionList.get(i), i, proxySampleCollectionList);
      if (Objects.nonNull(sampleCollectionSimilar) && Objects.isNull(patientTestDetailProjectionList.get(i).getSampleCollectionId())) {
        //already sample collected for similar patientTestDetail previously, so updating this patientTestDetail
        var patientTestDetailFormDb = patientTestDetailRepository.findById(patientTestDetailProjectionList.get(i).getPatientTestDetailId())
          .orElseThrow(() -> new UserInformException("Unexpected error"));
        patientTestDetailFormDb.setSampleCollection(sampleCollectionSimilar);
        patientTestDetailFormDb.setStatus(PathologyStatusEnum.SAMPLE_COLLECTION);
        patientTestDetailFormDb.setCollectedAt(LocalDateTime.now());
        patientTestDetailFormDb.setCollectedBy(currentEmployeeProvider.getCurrentEmployee().getId());
        patientTestDetailFormDb.setCanceled(false);
        patientTestDetailRepository.save(patientTestDetailFormDb);
      }
      if (Objects.isNull(sampleCollectionSimilar) && Objects.isNull(patientTestDetailProjectionList.get(i).getSampleCollectionId())) {
        var sc = SampleCollectionTransformService.toSampleCollection(patientTestDetailProjectionList.get(i));
        sc.setBarcodeUid(barcodeGenerator());
        var scSaved = sampleCollectionRepository.save(sc);
        proxySampleCollectionList.add(scSaved);
        var ptdFromDb = patientTestDetailRepository.findById(patientTestDetailProjectionList.get(i).getPatientTestDetailId())
          .orElseThrow(() -> new UserInformException("Unexpected error"));
        //todo set other props
        ptdFromDb.setSampleCollection(new SampleCollection().setId(scSaved.getId()));
        ptdFromDb.setStatus(PathologyStatusEnum.SAMPLE_COLLECTION);
        ptdFromDb.setCollectedAt(LocalDateTime.now());
        ptdFromDb.setCollectedBy(currentEmployeeProvider.getCurrentEmployee().getId());
        ptdFromDb.setCanceled(false);
        patientTestDetailRepository.save(ptdFromDb);
      }
    }
    //patientTestService.generatingPatientReportNcId(patientTestDetailProjectionList.get(0).getPatientTestId());
    return StatusEnum.SAVE_SUCCESSFULLY.getValue();
  }

  @Transactional
  @Override
  public String save(List<PatientTestDetailProjection> patientTestDetailProjections) {

    if(Objects.isNull(patientTestDetailProjections) || patientTestDetailProjections.size() == 0){
      throw new UserInformException("In sample collection, Request parameter patientTestDetailProjections cannot be empty!");
    }

    var sampleCollectionList = SampleCollectionTransformService.toSampleCollectionList(patientTestDetailProjections);
    var sampleCollectionDistinctList = getUniqueSampleCollectionWithDepartmentAndSampleAndSampleContainer(sampleCollectionList);

    List<SampleCollection> sampleCollectionListTemp = new ArrayList<>();
    for (SampleCollection sampleCollection1 : sampleCollectionDistinctList) {
      QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
      BooleanBuilder bb = new BooleanBuilder();
      if(null!= sampleCollection1.getTestSampleContainer().getId() && StringUtils.isNotBlank(sampleCollection1.getTestSampleContainer().getId()) &&
         null!= sampleCollection1.getDepartmentId() && StringUtils.isNotBlank(sampleCollection1.getDepartmentId()) &&
         null!= sampleCollection1.getTestSample().getId() && StringUtils.isNotBlank(sampleCollection1.getTestSample().getId()) &&
         null!=sampleCollection1.getTestSampleContainer().getId() && StringUtils.isNotBlank(sampleCollection1.getTestSampleContainer().getId())) {
        bb.and(qSampleCollection.patientTestId.equalsIgnoreCase(sampleCollection1.getPatientTest().getId()))
          .and(qSampleCollection.departmentId.equalsIgnoreCase(sampleCollection1.getDepartmentId()))
          .and(qSampleCollection.testSampleId.equalsIgnoreCase(sampleCollection1.getTestSample().getId()))
          .and(qSampleCollection.testSampleContainerId.equalsIgnoreCase(sampleCollection1.getTestSampleContainer().getId()));
      } else {
        throw new UserInformException("DepartmentId, testSampleId and testSampleContainerId must not be empty!");
      }
      Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findOne(bb);
      if (sampleCollectionOptional.isPresent()) {
        sampleCollectionListTemp.add(sampleCollectionOptional.get());
      } else {
        sampleCollection1.setBarcodeUid(barcodeGenerator());
        log.info("barcode for sample collection {}", sampleCollection1.getBarcodeUid());
        sampleCollectionListTemp.add(sampleCollectionRepository.save(sampleCollection1));
      }
    }
    List<String> patientTestDetailIdList = patientTestDetailProjections.stream()
      .map(PatientTestDetailProjection::getPatientTestDetailId).collect(Collectors.toList());
    final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;

    List<PatientTestDetail> patientTestDetails = query.from(qPatientTestDetail)
      .where(qPatientTestDetail.id.in(patientTestDetailIdList))
      .fetch();

    for (int i = 0; i < patientTestDetails.size(); i++) {
      if (Objects.equals(patientTestDetails.get(i).getStatus(), PathologyStatusEnum.PENDING)) {
        for(int k = 0; k< patientTestDetailProjections.size(); k++) {
          if(patientTestDetails.get(i).getId().equalsIgnoreCase(patientTestDetailProjections.get(k).getPatientTestDetailId())) {
            for (int j = 0; j < sampleCollectionListTemp.size(); j++) {
              if (patientTestDetailProjections.get(k).getTestItemDepartmentId().equalsIgnoreCase(sampleCollectionListTemp.get(j).getDepartmentId())
                      && patientTestDetailProjections.get(k).getTestItemTestSampleId().equalsIgnoreCase(sampleCollectionListTemp.get(j).getTestSample().getId())
                      && patientTestDetailProjections.get(k).getTestItemSampleContainerId().equalsIgnoreCase(sampleCollectionListTemp.get(j).getTestSampleContainer().getId())) {
                patientTestDetails.get(i).setSampleCollection(new SampleCollection().setId(sampleCollectionListTemp.get(j).getId()));
                patientTestDetails.get(i).setStatus(PathologyStatusEnum.SAMPLE_COLLECTION);
                patientTestDetails.get(i).setTestSample(new TestSample().setId(patientTestDetailProjections.get(k).getTestItemTestSampleId()));
                patientTestDetails.get(i).setTestSampleContainer(new TestSampleContainer().setId(patientTestDetailProjections.get(k).getTestItemSampleContainerId()));
                patientTestDetails.get(i).setCollectedAt(LocalDateTime.now());
                patientTestDetails.get(i).setCollectedBy(currentEmployeeProvider.getCurrentEmployee().getId());
                patientTestDetails.get(i).setCollectedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
                patientTestDetails.get(i).setCanceled(false);
                if (Objects.nonNull(patientTestDetails.get(i).getCollectedCount())) {
                  patientTestDetails.get(i).setCollectedCount(patientTestDetails.get(i).getCollectedCount() + 1);
                } else {
                  patientTestDetails.get(i).setCollectedCount(1);
                }
              }
            }
          }
        }
      }
    }
    var patientTestDetailSaved = patientTestDetailRepository.saveAll(patientTestDetails);

    patientTestService.generatingPatientReportNcId(patientTestDetailSaved.get(0).getPatientTestId(),
            patientTestDetailSaved.stream().map(PatientTestDetail::getId).collect(Collectors.toList())
    );

    return StatusEnum.SAVE_SUCCESSFULLY.getValue();
  }

  public List<PatientTestDetailForResultProjection> concatenationTestReferenceValueForSameItemAttribute(
    List<PatientTestDetailForResultProjection> patientTestDetailForResultProjectionList) {

    if (patientTestDetailForResultProjectionList != null && patientTestDetailForResultProjectionList.size() == 1) {
      return patientTestDetailForResultProjectionList;
    } else if (Objects.isNull(patientTestDetailForResultProjectionList)) {
      return null;
    }

    PatientTestDetailForResultProjection patientTestDetailForResultProjection = null;
    List<PatientTestDetailForResultProjection> patientTestDetailForResultProjectionList1 = new ArrayList<>();

    for (int i = 0; i < patientTestDetailForResultProjectionList.size() - 1; i++) {
      if (patientTestDetailForResultProjectionList.get(i).getTestItemAttributeId()
        .equals(patientTestDetailForResultProjectionList.get(i + 1).getTestItemAttributeId())) {
        if (Objects.isNull(patientTestDetailForResultProjection)) {
          patientTestDetailForResultProjection = patientTestDetailForResultProjectionList.get(i);
          patientTestDetailForResultProjection.setNormalRange(patientTestDetailForResultProjection.getGender()
            + ": " + patientTestDetailForResultProjection.getNormalRange());
        }
        patientTestDetailForResultProjection.setNormalRange(
          patientTestDetailForResultProjection.getNormalRange() + ", "
            + patientTestDetailForResultProjectionList.get(i + 1).getGender() + ": "
            + patientTestDetailForResultProjectionList.get(i + 1).getNormalRange());

      } else {
        patientTestDetailForResultProjectionList1.add(patientTestDetailForResultProjectionList.get(i));
        if (Objects.nonNull(patientTestDetailForResultProjection)) {
          patientTestDetailForResultProjectionList1.add(patientTestDetailForResultProjection);
          patientTestDetailForResultProjection = null;
        }
      }

      if (Objects.nonNull(patientTestDetailForResultProjection) && patientTestDetailForResultProjectionList.size() == i + 1) {
        patientTestDetailForResultProjectionList1.add(patientTestDetailForResultProjection);
        patientTestDetailForResultProjection = null;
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
    final JPAQuery<SampleCollection> query = new JPAQuery<>(entityManager);
    final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;

    SampleCollection sampleCollection = query
            .from(qSampleCollection)
            .where(qSampleCollection.barcodeUid.eq(barcode))
            .fetchFirst();

    if (Objects.nonNull(sampleCollection)) {
      List<PatientTestDetail> patientTestDetails = patientTestDetailRepository.findBySampleCollectionId(sampleCollection.getId());

      List<PatientTestDetail> patientTestDetailsWithoutCancel = patientTestDetails.stream()
        .filter(patientTestDetail -> null != patientTestDetail.getCanceled()
          && !patientTestDetail.getCanceled()).collect(Collectors.toList());

      List<PatientTestDetail> patientTestDetailsCancelList = patientTestDetails.stream()
        .filter(patientTestDetail -> null != patientTestDetail.getCanceled()
          && patientTestDetail.getCanceled()).collect(Collectors.toList());

      if (patientTestDetailsWithoutCancel.size() > 0) {
        patientTestDetailsWithoutCancel.forEach(patientTestDetail -> {
          patientTestDetail.setReceivedBy(currentEmployeeProvider.getCurrentEmployee().getId());
          patientTestDetail.setReceivedAt(LocalDateTime.now());
          patientTestDetail.setStatus(PathologyStatusEnum.SAMPLE_RECEIVED);
        });
        patientTestDetailRepository.saveAll(patientTestDetailsWithoutCancel);
        return StatusEnum.SAMPLE_RECEIVED.getValue();
      } else if (patientTestDetailsCancelList.size() > 0) {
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
    patientTestDetail.setStatus(PathologyStatusEnum.PENDING);
    patientTestDetailRepository.save(patientTestDetail);
    return StatusEnum.SAMPLE_RECOLLECT.getValue();
  }

  @Override
  public Page<SampleCollectionDto> searchSampleCollectionPage(SampleCollectionDto sampleCollectionDto) {
    if (sampleCollectionDto == null) {
      throw new NotFoundException("sampleCollectionDto cannot be empty!");
    }
    Pageable pageable = PageRequest.of(sampleCollectionDto.getOffset(),
      sampleCollectionDto.getSize(), Sort.by("createdDate").descending());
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
    String barcodeValue = "S" + "1" + year + month + date;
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
        .where(qSampleCollection.barcodeUid.like("%" + barcodeValue + "%"))
        .orderBy(qSampleCollection.id.desc())
        .fetchFirst();
    }
  }

  public List<SampleCollection> getUniqueSampleCollectionWithDepartmentAndSampleAndSampleContainer(List<SampleCollection> sampleCollectionList){
    final Map<List<?>, Boolean> chm = new ConcurrentHashMap<>();
    return sampleCollectionList.stream()
            .filter(e-> predicate(e, chm))
            .collect(Collectors.toList());
  }

  private static boolean predicate(SampleCollection sampleCollection, Map<List<?>, Boolean> chm) {
    if(null==sampleCollection.getDepartmentId() && null==sampleCollection.getTestSample().getId() && null==sampleCollection.getTestSampleContainer().getId()) {
      throw new NotFoundException("DepartmentId, testSampleId and testSampleContainerId must not be empty!");
    }
    return chm.putIfAbsent(List.of(sampleCollection.getDepartmentId(), sampleCollection.getTestSample().getId(), sampleCollection.getTestSampleContainer().getId()), Boolean.TRUE) == null;
  }

}
