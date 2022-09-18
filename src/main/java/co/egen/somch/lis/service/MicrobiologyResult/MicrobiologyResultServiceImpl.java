package co.egen.somch.lis.service.MicrobiologyResult;

import co.egen.somch.lis.dto.MicrobiologyResultSaveDto;
import co.egen.somch.lis.entity.MicrobiologyResult;
import co.egen.somch.lis.entity.QMicrobiologyResult;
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
    public MicrobiologyResultSaveDto saveMicrobiologyResult(MicrobiologyResultSaveDto microbiologyResultSaveDto) {
        log.info("save MicrobiologyResult");
        MicrobiologyResult microbiologyResult = new MicrobiologyResult();
        if (null != microbiologyResultSaveDto.getId())
            return updateMicrobiologyResult(microbiologyResultSaveDto);
        return MicrobiologyResultTransformService.toMicrobiologyResultReturnDTO(
                microbiologyResultRepository.save(MicrobiologyResultTransformService.toMicrobiologyResult(microbiologyResult, microbiologyResultSaveDto)),
                microbiologyResultSaveDto);
    }

    @Override
    public MicrobiologyResultSaveDto updateMicrobiologyResult(MicrobiologyResultSaveDto microbiologyResultSaveDto) {
        log.info("updateMicrobiologyResult");
        MicrobiologyResult microbiologyResult = new MicrobiologyResult();
        return MicrobiologyResultTransformService.toMicrobiologyResultReturnDTO(
                microbiologyResultRepository.save(MicrobiologyResultTransformService.toMicrobiologyResult(microbiologyResult, microbiologyResultSaveDto)),
                microbiologyResultSaveDto);
    }

    @Override
    public MicrobiologyReportProjection getMicrobiologyResultByPatientTestDetailId(String id) {
        log.info("getMicrobiologyResultByPatientTestDetailId {} ", id);
        if (null == id) {
            throw new IllegalArgumentException("patient test details id  cannot be empty!");
        }
        Predicate byPatientTestDetailId = MicrobiologyResultPredicate.findByPatientTestDetailId(id);
        final QMicrobiologyResult qMicrobiologyResult = QMicrobiologyResult.microbiologyResult;
        final JPAQuery<MicrobiologyResult> query = new JPAQuery<>(entityManager);

        query.from(qMicrobiologyResult)
                .where(byPatientTestDetailId);

        return query.select(new QMicrobiologyReportProjection(
                qMicrobiologyResult.id,
                qMicrobiologyResult.growthNoGrowthMethod.id,
                qMicrobiologyResult.incubation.id,
                qMicrobiologyResult.growthNoGrowthText.id,
                qMicrobiologyResult.growthShowA.id,
                qMicrobiologyResult.growthUnitA.id,
                qMicrobiologyResult.growthShowB.id,
                qMicrobiologyResult.growthUnitB.id,
                qMicrobiologyResult.growthShowC.id,
                qMicrobiologyResult.growthUnitC.id
        )).fetchFirst();

    }


}
