package co.egen.somch.lis.service.MicrobiologyResult;

import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.entity.MicrobiologyResult;
import co.egen.somch.lis.entity.QMicrobiologyMiscSetup;
import co.egen.somch.lis.entity.QMicrobiologyResult;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.projection.MicrobiologyReportProjection;
import co.egen.somch.lis.projection.QMicrobiologyReportProjection;
import co.egen.somch.lis.repository.MicrobiologyResultRepository;
import co.egen.somch.lis.service.predicate.MicrobiologyResultPredicate;
import co.egen.somch.lis.service.transform.MicrobiologyResultTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Slf4j
@Service
@AllArgsConstructor
public class MicrobiologyResultServiceImpl implements MicrobiologyResultService {
    private final MicrobiologyResultRepository microbiologyResultRepository;
    private final EntityManager entityManager;

    @Override
    public MicrobiologyResultDto saveMicrobiologyResult(MicrobiologyResultDto microbiologyResultDto) {
        log.info("save MicrobiologyResult");
        MicrobiologyResult microbiologyResult = new MicrobiologyResult();
        return MicrobiologyResultTransformService.toMicrobiologyResultDTO(
                microbiologyResultRepository.save(MicrobiologyResultTransformService.toMicrobiologyResult(microbiologyResult, microbiologyResultDto)),
                microbiologyResultDto);
    }

    @Override
    public MicrobiologyResultDto updateMicrobiologyResult(MicrobiologyResultDto microbiologyResultDto) {
        log.info("updateMicrobiologyResult");
        MicrobiologyResult microbiologyResult = new MicrobiologyResult();
        return MicrobiologyResultTransformService.toMicrobiologyResultDTO(
                microbiologyResultRepository.save(MicrobiologyResultTransformService.toMicrobiologyResult(microbiologyResult, microbiologyResultDto)),
                microbiologyResultDto);
    }

    @Override
    public MicrobiologyReportProjection getMicrobiologyResultByPatientTestDetailId(String id) {
        log.info("getMicrobiologyResultByPatientTestDetailId {} ", id);
        if (null == id) {
            throw new IllegalArgumentException("patient test details id  cannot be empty!");
        }
        Predicate byPatientTestDetailId = MicrobiologyResultPredicate.findByPatientTestDetailId(id);

        final QMicrobiologyMiscSetup qMicrobiologyMiscSetup = QMicrobiologyMiscSetup.microbiologyMiscSetup;
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QMicrobiologyResult qMicrobiologyResult = QMicrobiologyResult.microbiologyResult;
        final JPAQuery<AnalyzerAttributeAligning> query = new JPAQuery<>(entityManager);

        query.from(qMicrobiologyResult)
                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthNoGrowthMethod.id))
                .leftJoin(qPatientTestDetail).on(qPatientTestDetail.id.eq(qMicrobiologyResult.patientTestDetail.id))
                .where(byPatientTestDetailId);

        return query.select(new QMicrobiologyReportProjection(
                qMicrobiologyResult.id,
                qMicrobiologyResult.growthNoGrowthMethod,
                qMicrobiologyResult.incubation,
                qMicrobiologyResult.growthNoGrowthText,
                qMicrobiologyResult.growthShowA,
                qMicrobiologyResult.growthUnitA,
                qMicrobiologyResult.growthShowB,
                qMicrobiologyResult.growthUnitB,
                qMicrobiologyResult.growthShowC,
                qMicrobiologyResult.growthUnitC,
                qPatientTestDetail
        )).fetchFirst();
    }


}
