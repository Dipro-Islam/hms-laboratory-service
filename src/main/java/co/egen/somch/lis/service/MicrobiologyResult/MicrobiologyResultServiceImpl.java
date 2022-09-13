package co.egen.somch.lis.service.MicrobiologyResult;

import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.entity.MicrobiologyResult;
import co.egen.somch.lis.repository.MicrobiologyResultRepository;
import co.egen.somch.lis.service.transform.MicrobiologyResultTransformService;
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
    public MicrobiologyResult getMicrobiologyResultByPatientTestDetailId(String id) {
        log.info("getMicrobiologyResultByPatientTestDetailId {} ", id);
        if (null == id) {
            throw new IllegalArgumentException("patient test details id  cannot be empty!");
        }
//        Predicate byPatientTestDetailId = MicrobiologyResultPredicate.findByPatientTestDetailId(id);
//
//        final QMicrobiologyMiscSetup qMicrobiologyMiscSetup = QMicrobiologyMiscSetup.microbiologyMiscSetup;
//        final QMicrobiologyResult qMicrobiologyResult = QMicrobiologyResult.microbiologyResult;
//        final JPAQuery<MicrobiologyResult> query = new JPAQuery<>(entityManager);
//
//        query.from(qMicrobiologyResult)
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthNoGrowthMethod.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.incubation.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthNoGrowthText.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthShowA.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthUnitA.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthShowB.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthUnitB.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthShowC.id))
//                .leftJoin(qMicrobiologyMiscSetup).on(qMicrobiologyMiscSetup.id.eq(qMicrobiologyResult.growthUnitC.id))
//
//                .where(byPatientTestDetailId);
//
//        return query.select(new QMicrobiologyReportProjection(
//                qMicrobiologyResult.id,
//                qMicrobiologyResult.growthNoGrowthMethod,
//                qMicrobiologyResult.incubation,
//                qMicrobiologyResult.growthNoGrowthText,
//                qMicrobiologyResult.growthShowA,
//                qMicrobiologyResult.growthUnitA,
//                qMicrobiologyResult.growthShowB,
//                qMicrobiologyResult.growthUnitB,
//                qMicrobiologyResult.growthShowC,
//                qMicrobiologyResult.growthUnitC,
//                qMicrobiologyResult.patientTestDetail
//        )).fetchFirst();
        return microbiologyResultRepository.getMicrobiologyResultByPatientTestDetailsId(id);
    }


}
