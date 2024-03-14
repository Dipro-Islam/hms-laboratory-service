package co.egen.somch.lis.service.MicrobiologyResult;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.lis.dto.MicrobiologyReportObjDto;
import co.egen.somch.lis.dto.MicrobiologyResultDto;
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
import java.util.Objects;

@Slf4j
@Service
@AllArgsConstructor
@org.springframework.transaction.annotation.Transactional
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
            throw new UserInformException("patient test details id  cannot be empty!");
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
                qMicrobiologyResult.organismA.id,
                qMicrobiologyResult.organismUnitA.id,
                qMicrobiologyResult.organismB.id,
                qMicrobiologyResult.organismUnitB.id,
                qMicrobiologyResult.organismC.id,
                qMicrobiologyResult.organismUnitC.id
        )).fetchFirst();

    }

    @Override
    public MicrobiologyReportObjDto getMicrobiologyResultObjByPatientTestDetailId(String patientDetailsId) {
        log.info("getMicrobiologyResultObjByPatientTestDetailId {} ", patientDetailsId);
        if (null == patientDetailsId) {
            throw new UserInformException("patient test details id  cannot be empty!");
        }
        Predicate byPatientTestDetailId = MicrobiologyResultPredicate.findByPatientTestDetailId(patientDetailsId);
        final QMicrobiologyResult qMicrobiologyResult = QMicrobiologyResult.microbiologyResult;
        final JPAQuery<MicrobiologyResult> query = new JPAQuery<>(entityManager);

        var microbiologyResult = query.from(qMicrobiologyResult)
                .where(byPatientTestDetailId).fetchFirst();
        if(Objects.isNull(microbiologyResult)) {
            return null;
        }
        return MicrobiologyReportObjDto
                .builder()
                .patientTestDetailsId(Objects.nonNull(microbiologyResult.getPatientTestDetail())? microbiologyResult.getPatientTestDetail().getId(): null)
                .growthNoGrowthMethod(Objects.nonNull(microbiologyResult.getGrowthNoGrowthMethod())? microbiologyResult.getGrowthNoGrowthMethod().getValue() : null)
                .incubation(Objects.nonNull(microbiologyResult.getIncubation())?microbiologyResult.getIncubation().getValue() : null)
                .growthNoGrowthText(Objects.nonNull(microbiologyResult.getGrowthNoGrowthText())?microbiologyResult.getGrowthNoGrowthText().getValue() : null)
                .organismA(Objects.nonNull(microbiologyResult.getOrganismA())?microbiologyResult.getOrganismA().getValue() : null)
                .organismUnitA(Objects.nonNull(microbiologyResult.getOrganismUnitA())?microbiologyResult.getOrganismUnitA().getValue() : null)
                .organismB(Objects.nonNull(microbiologyResult.getOrganismB())?microbiologyResult.getOrganismB().getValue() : null)
                .organismUnitB(Objects.nonNull(microbiologyResult.getOrganismUnitB())?microbiologyResult.getOrganismUnitB().getValue() : null)
                .organismC(Objects.nonNull(microbiologyResult.getOrganismC())?microbiologyResult.getOrganismC().getValue() : null)
                .organismUnitC(Objects.nonNull(microbiologyResult.getOrganismUnitC())?microbiologyResult.getOrganismUnitC().getValue() : null)
                .build();

    }


}
