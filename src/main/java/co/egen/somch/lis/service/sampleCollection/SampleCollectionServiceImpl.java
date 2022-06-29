package co.egen.somch.lis.service.sampleCollection;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.lis.dto.QSampleCollectionBarcodeDto;
import co.egen.somch.lis.dto.SampleCollectionBarcodeDto;
import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailProjection;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.entity.QTestSampleContainer;
import co.egen.somch.lis.entity.SampleCollection;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.enums.SampleCollectionStatus;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.SampleCollectionRepository;
import co.egen.somch.lis.repository.TestItemRepository;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.predicate.SampleCollectionPredicate;
import co.egen.somch.lis.service.predicate.TestItemPredicateService;
import co.egen.somch.lis.service.transform.SampleCollectionTransformService;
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
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

@AllArgsConstructor
@Slf4j
@Service
public class SampleCollectionServiceImpl implements SampleCollectionService{
    private final SampleCollectionRepository sampleCollectionRepository;
    private final EntityManager entityManager;
    private final PatientTestDetailRepository patientTestDetailRepository;
    private final TestItemRepository testItemRepository;

    @Override
    public SampleCollectionDto save(SampleCollectionDto sampleCollectionDto) {
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(),
                sampleCollectionRepository.save(SampleCollectionTransformService.toSampleCollection(new SampleCollection(), sampleCollectionDto)));
    }

    @Override
    public String save(List<PatientTestDetailProjection> patientTestDetailProjections) {
        List<SampleCollection> sampleCollection = SampleCollectionTransformService.toSampleCollectionList(new ArrayList<>(), patientTestDetailProjections);
        var sampleCollections =sampleCollection.stream().filter(
                distinctByKeys(SampleCollection::getDepartmentId, SampleCollection::getSampleId, SampleCollection::getSampleContainerId)).collect(Collectors.toList());
        List<SampleCollection> sampleCollectionList = new ArrayList<>();
        for(SampleCollection sampleCollection1 : sampleCollections) {
            Predicate sampleCollectionPredicate = SampleCollectionPredicate.searchSampleCollectionByDepartmentIdAndSampleIdAndSampleContainerIdAndInvoiceId(sampleCollection1);
            Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findOne(sampleCollectionPredicate);

            if(sampleCollectionOptional.isPresent()) {
                sampleCollectionList.add(sampleCollectionOptional.get());
            } else {
                sampleCollection1.setBarcodeUid(barcodeGenerator());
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

        for(int i=0; i<patientTestDetails.size(); i++) {
            if(patientTestDetails.get(i).getStatus()==0) {
                for (int j = 0; j < sampleCollectionList.size(); j++) {
                    if (patientTestDetailProjections.get(i).getDepartmentId().equalsIgnoreCase(sampleCollectionList.get(j).getDepartmentId())
                            && patientTestDetailProjections.get(i).getTestSampleId().equalsIgnoreCase(sampleCollectionList.get(j).getSampleId())
                            && patientTestDetailProjections.get(i).getContainerId().equalsIgnoreCase(sampleCollectionList.get(j).getSampleContainerId())) {

                        patientTestDetails.get(i).setSampleCollection(new SampleCollection().setId(sampleCollectionList.get(j).getId()));
                        patientTestDetails.get(i).setStatus(SampleCollectionStatus.SAMPLE_COLLECTION.getValue());
                        patientTestDetails.get(i).setDepartmentId(patientTestDetailProjections.get(i).getDepartmentId());
                        patientTestDetails.get(i).setTestSample(new TestSample().setId(patientTestDetailProjections.get(i).getTestSampleId()));
                        patientTestDetails.get(i).setTestSampleContainer(new TestSampleContainer().setId(patientTestDetailProjections.get(i).getContainerId()));
                    }
                }
            }

        }
        patientTestDetailRepository.saveAll(patientTestDetails);
        return StatusEnum.SAVE_SUCCESSFULLY.getValue();
    }

    @Override
    public SampleCollectionDto update(SampleCollectionDto sampleCollectionDto) {
        Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findById(sampleCollectionDto.getId());
        if(sampleCollectionOptional.isEmpty()) {
            throw new NotFoundException(String.format("Sample Collection is not found with id [%s]", sampleCollectionDto.getId()));
        }
        AtomicReference<SampleCollection> sampleCollectionAtomicReference = new AtomicReference<>();
        sampleCollectionOptional.ifPresent(analyzer-> {
            sampleCollectionAtomicReference.set(sampleCollectionRepository.save(SampleCollectionTransformService.toSampleCollection(sampleCollectionOptional.get(), sampleCollectionDto)));
        });
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(), sampleCollectionAtomicReference.get());
    }

    @Override
    public void delete(String id) {
        sampleCollectionRepository.deleteById(id);
    }

    @Override
    public SampleCollectionDto getById(String id) {
        if(StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("sample collection Id cannot be empty [%s]",id));
        }
        Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findById(id);
        if(sampleCollectionOptional.isEmpty()) {
            throw new NotFoundException(String.format("sample collection is not found with id [%s]", id));
        }
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(), sampleCollectionOptional.get());
    }

    @Override
    public Page<SampleCollectionDto> searchSampleCollectionPage(SampleCollectionDto sampleCollectionDto) {
        if(sampleCollectionDto==null) {
            throw new NotFoundException("sampleCollectionDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(sampleCollectionDto.getOffset(), sampleCollectionDto.getSize(), Sort.by("id").descending());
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

    @Override
    public byte[] generateBarcodeLabel(List<String> barcodes) throws JRException {

        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/pathology_barcode.jrxml");
        if(Objects.isNull(reportFile)) {
            return new byte[0];
        }
        List<SampleCollectionBarcodeDto> barcodeList = getSampleCollectionBarcodeReportInfos(barcodes);
        Map<String, Object> params = new HashMap<>();
        params.put("barcodeList",barcodeList);

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(barcodeList)));

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    @Override
    public List<SampleCollectionBarcodeDto> getSampleCollectionBarcodeReportInfos(List<String> barcodes) {

        Predicate predicate = SampleCollectionPredicate.searchSampleCollections(barcodes);
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final QTestItem qTestItem = QTestItem.testItem;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestSample qTestSample = QTestSample.testSample;
        final JPAQuery<SampleCollection> query = new JPAQuery<>(entityManager);
        query.from(qSampleCollection)
                .leftJoin(qSampleCollection.testSample, qTestSample)
                .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
                .leftJoin(qSampleCollection.patientTest, qPatientTest)
                .where(predicate)
                .orderBy(qSampleCollection.createdDate.desc());

        List<SampleCollectionBarcodeDto> sampleCollectionBarcodeDtos =
                query.select(new QSampleCollectionBarcodeDto(
                qSampleCollection.id,
                qSampleCollection.barcodeUid,
                qPatientTest.patientId,
                qPatientTest.dob
        )).fetch();

        List<String> sampleCollectionIds = new ArrayList<>();
        sampleCollectionBarcodeDtos.forEach((e) -> sampleCollectionIds.add(e.getId()));

        Predicate patientTestDetailPredicate = PatientTestDetailPredicate.getPatientTestDetail(sampleCollectionIds);
        final JPAQuery<PatientTestDetail> query1 = new JPAQuery<>(entityManager);

        query1.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem)
                .where(patientTestDetailPredicate)
                .orderBy(qPatientTestDetail.id.asc());

        List<SampleCollectionBarcodeDto> sampleCollectionBarcodeDtos1 =
                query1.select(new QSampleCollectionBarcodeDto(
                        qPatientTestDetail.sampleCollectionId,
                        qTestItem.testItemCode,
                        qPatientTestDetail.id
                )).fetch();

        for(int i=0; i<sampleCollectionBarcodeDtos.size(); i++) {
            String testName = StringUtils.EMPTY;
            for (int j= 0; j<sampleCollectionBarcodeDtos1.size(); j++) {
                if(sampleCollectionBarcodeDtos.get(i).getId().equals(sampleCollectionBarcodeDtos1.get(j).getId())) {
                    testName+= sampleCollectionBarcodeDtos1.get(j).getTestName() + ", ";
                    sampleCollectionBarcodeDtos1.remove(j);
                }
            }
            sampleCollectionBarcodeDtos.get(i).setTestShortNameList(testName);
        }

        return sampleCollectionBarcodeDtos.stream().map(sampleCollectionBarcodeDto -> SampleCollectionBarcodeDto.builder()
                .barcodeUid(sampleCollectionBarcodeDto.getBarcodeUid())
                .age(getAge(sampleCollectionBarcodeDto.getDob().toLocalDate()))
                .patientId(sampleCollectionBarcodeDto.getPatientId())
                .testShortNameList(sampleCollectionBarcodeDto.getTestShortNameList())
                .build()
        ).collect(Collectors.toList());
    }

    public String barcodeGenerator() {
        synchronized (this) {
            LocalDate localDate = LocalDate.now();
            String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
            String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
            String barcodeValue = "S" + "01" + year + month;
            var sampleCollectionDb = this.getFirstBarcodeByBarcodeUid(barcodeValue);
            String barcodeAuto;
            if (null != sampleCollectionDb) {
                barcodeAuto = barcodeValue + StringUtil.joinerStringLastPartIncrement(sampleCollectionDb.getBarcodeUid(), 7, 1);
            } else {
                barcodeAuto = barcodeValue + StringUtil.intToZeroAddedString(1, 7);
            }
            return barcodeAuto;
        }
    }

    private SampleCollection getFirstBarcodeByBarcodeUid(String barcodeValue) {
        synchronized (this) {
            final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
            final JPAQuery<SampleCollection> query = new JPAQuery<>(entityManager);

            return query.from(qSampleCollection)
                    .where(
                            qSampleCollection.barcodeUid.like("%" + barcodeValue + "%")
                    )
                    .orderBy(qSampleCollection.id.desc())
                    .fetchFirst();
        }
    }

    private <T> java.util.function.Predicate<T> distinctByKeys(final Function<? super T, ?>... keyExtractors)
    {
        final Map<List<?>, Boolean> seen = new ConcurrentHashMap<>();

        return t ->
        {
            final List<?> keys = Arrays.stream(keyExtractors)
                    .map(ke -> ke.apply(t))
                    .collect(Collectors.toList());

            return seen.putIfAbsent(keys, Boolean.TRUE) == null;
        };
    }

    private static String getAge(LocalDate dob) {
        Period period = Period.between(dob, LocalDate.now());
        StringBuilder sb = new StringBuilder().append(period.getYears() + "Y ")
                .append(period.getMonths() + "M ")
                .append(period.getDays() + "D");
        return sb.toString();
    }

}
