package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.ResultEntrySearchDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailProjection;
import co.egen.somch.lis.dto.projection.QPatientTestDetailProjection;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QAnalyzer;
import co.egen.somch.lis.entity.QAnalyzerAttributeAligning;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.entity.QTestSampleContainer;
import co.egen.somch.lis.projection.QResultEntryProjection;
import co.egen.somch.lis.projection.ResultEntryProjection;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@AllArgsConstructor
@Slf4j
@Service
public class PatientTestDetailServiceImpl implements PatientTestDetailService {

    private final PatientTestDetailRepository patientTestDetailRepository;
    private final EntityManager entityManager;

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
    public PatientTestDetailDto getById(String id) {
        if(StringUtils.isBlank(id)) {
            throw new NotFoundException(String.format("patientId cannot be empty [%s]",id));
        }
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(id).orElseThrow();
        return PatientTestDetailTransformService.toPatientTestDetailDto(patientTestDetail, new PatientTestDetailDto());
    }

    @Override
    public Page<PatientTestDetailProjection> searchPatientTestDetailPage(PatientTestDetailDto patientTestDetailDto) {
        if (patientTestDetailDto == null) {
            throw new NotFoundException("patientTestDetailDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(patientTestDetailDto.getPage(), patientTestDetailDto.getSize(), Sort.by("id").descending());
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetail(patientTestDetailDto);

        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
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
                .leftJoin(qPatientTestDetail.sampleCollection,qSampleCollection)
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
                    qPatientTest.patientNcId,
                    qTestItem.itemName,
                    qTestItem.id,
                    qTestItem.departmentName,
                    qTestItem.departmentId,
                    qTestItem.testSample.sampleName,
                    qTestItem.testSample.id,
                    qTestItem.testSampleContainer.sampleContainerName,
                    qTestItem.testSampleContainer.id,
                    qPatientTestDetail.status,
                    qPatientTest.genderName,
                    qPatientTest.dob,
                    qPatientTest.patientName,
                    qPatientTest.invoiceDate,
                    qPatientTestDetail.urgentFlag,
                    qTestItem.urgentReportTime,
                    qTestItem.normalReportTime,
                    qSampleCollection.barcodeUid
            )).fetch();
        return new PageImpl<>(patientTestDetailProjections, pageable, query.fetchCount());
    }

    @Override
    public Page<ResultEntryProjection> resultEntryList(ResultEntrySearchDto resultEntrySearchDto, Pageable pageable) {
        Predicate predicate = PatientTestDetailPredicate.searchPatientTestDetailForResultEntryForm(resultEntrySearchDto);

        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
        final QAnalyzer qAnalyzer = QAnalyzer.analyzer;

        final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);
        patientTestDetailJPAQuery.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.patientTest, qPatientTest)
                .leftJoin(qTestItem).on(qPatientTestDetail.testItemId.eq(qTestItem.id))
                .leftJoin(qAnalyzerAttributeAligning).on(qPatientTestDetail.testItemId.eq(qAnalyzerAttributeAligning.testItemId))
                .leftJoin(qAnalyzer).on(qAnalyzerAttributeAligning.analyzerAttribute.analyzer.id.eq(qAnalyzer.id))
                .where(predicate)
                .orderBy(qPatientTestDetail.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<ResultEntryProjection> resultEntryProjectionList =
                patientTestDetailJPAQuery.select(new QResultEntryProjection(
                        qPatientTestDetail.id,
                        qPatientTest.patientId,
                        qPatientTest.patientName,
                        qPatientTest.admissionId,
                        qPatientTest.invoiceNcId,
                        qTestItem.itemName,
                        qTestItem.departmentName,
                        qAnalyzer.analyzerName,
                        qPatientTestDetail.status
                )).fetch();
        return new PageImpl<>(resultEntryProjectionList, pageable, patientTestDetailJPAQuery.fetchCount());

    }
}
