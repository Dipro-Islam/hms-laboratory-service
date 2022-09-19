package co.egen.somch.lis.service.MicrobiologyResult;

import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.entity.MicrobiologyResult;
import co.egen.somch.lis.entity.QMicrobiologyResult;
import co.egen.somch.lis.projection.MicrobiologyReportObjProjection;
import co.egen.somch.lis.projection.MicrobiologyReportProjection;
import co.egen.somch.lis.projection.QMicrobiologyReportObjProjection;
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
import java.util.List;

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
        if (null != microbiologyResultDto.getId())
            return updateMicrobiologyResult(microbiologyResultDto);
        return MicrobiologyResultTransformService.toMicrobiologyResultReturnDTO(
                microbiologyResultRepository.save(MicrobiologyResultTransformService.toMicrobiologyResult(microbiologyResult, microbiologyResultDto)),
                microbiologyResultDto);
    }

    @Override
    public MicrobiologyResultDto updateMicrobiologyResult(MicrobiologyResultDto microbiologyResultDto) {
        log.info("updateMicrobiologyResult");
        MicrobiologyResult microbiologyResult = new MicrobiologyResult();
        return MicrobiologyResultTransformService.toMicrobiologyResultReturnDTO(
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

    @Override
    public MicrobiologyReportObjProjection getMicrobiologyResultObjByPatientTestDetailId(String patientDetailsId) {
        log.info("getMicrobiologyResultByPatientTestDetailId {} ", patientDetailsId);
        if (null == patientDetailsId) {
            throw new IllegalArgumentException("patient test details id  cannot be empty!");
        }
        Predicate byPatientTestDetailId = MicrobiologyResultPredicate.findByPatientTestDetailId(patientDetailsId);
        final QMicrobiologyResult qMicrobiologyResult = QMicrobiologyResult.microbiologyResult;
        final JPAQuery<MicrobiologyResult> query = new JPAQuery<>(entityManager);

        query.from(qMicrobiologyResult)
                .where(byPatientTestDetailId);

        return query.select(new QMicrobiologyReportObjProjection(
                qMicrobiologyResult.patientTestDetail.id,
                qMicrobiologyResult.growthNoGrowthMethod.value,
                qMicrobiologyResult.incubation.value,
                qMicrobiologyResult.growthNoGrowthText.value,
                qMicrobiologyResult.growthShowA.value,
                qMicrobiologyResult.growthUnitA.value,
                qMicrobiologyResult.growthShowB.value,
                qMicrobiologyResult.growthUnitB.value,
                qMicrobiologyResult.growthShowC.value,
                qMicrobiologyResult.growthUnitC.value
        )).fetchFirst();

    }


}
