package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.PatientTestResultLog;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestItemAttributeGroup;
import co.egen.somch.lis.projection.PatientTestDetailForResultProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PatientTestResultTransformService {

    public static PatientTestResult toPatientTestResult(PatientTestResult patientTestResult, PatientTestResultDto patientTestResultDto) {
        return patientTestResult.setId(patientTestResultDto.getId())
                .setTestResult(patientTestResultDto.getTestResult())
                .setPathinvoicedtlId(patientTestResultDto.getPathinvoicedtlId())
                .setInvoicedtlId(patientTestResultDto.getInvoicedtlId())
                .setLabId(patientTestResultDto.getLabId())
                .setItemId(patientTestResultDto.getItemId())
                .setAnalyzerId(patientTestResultDto.getAnalyzerId())
                .setTestAttributeId(patientTestResultDto.getTestAttributeId())
                .setAttributeSerialNo(patientTestResultDto.getAttributeSerialNo())
                .setAttributeName(patientTestResultDto.getAttributeName())
                .setMachineAttribute(patientTestResultDto.getMachineAttribute())
                .setReportText(patientTestResultDto.getReportText())
                .setResult(patientTestResultDto.getResult())
                .setResult1(patientTestResultDto.getResult1())
                .setResult2(patientTestResultDto.getResult2())
                .setResult3(patientTestResultDto.getResult3())
                .setComments(patientTestResultDto.getComments())
                .setNote(patientTestResultDto.getNote())
                .setInterpretation(patientTestResultDto.getInterpretation())
                .setPlainText(patientTestResultDto.getPlainText())
                .setUnit(patientTestResultDto.getUnit())
                .setTestGroupId(patientTestResultDto.getTestGroupId())
                .setGroupTxt(patientTestResultDto.getGroupTxt())
                .setReferencevalueId(patientTestResultDto.getReferencevalueId())
                .setReferencevalue(patientTestResultDto.getReferencevalue())
                .setTestMethod(patientTestResultDto.getTestMethod())
                .setShowInd(patientTestResultDto.getShowInd())
                .setShowInRep(patientTestResult.getShowInRep())
                .setResultType(patientTestResultDto.getResultType())
                .setMachineInt(patientTestResultDto.getMachineInt())
                .setMachineValArrived(patientTestResultDto.getMachineValArrived())
                .setMacResArrOn(patientTestResultDto.getMacResArrOn())
                .setMacResDone(patientTestResultDto.getMacResDone())
                .setOriginalResult(patientTestResultDto.getOriginalResult())
                .setRepeatQty(patientTestResultDto.getRepeatQty());
    }

    public static PatientTestResultDto toPatientTestResultDto(PatientTestResult patientTestResult, PatientTestResultDto patientTestResultDto) {
        return patientTestResultDto.setId(patientTestResult.getId())
                .setTestResult(patientTestResult.getTestResult())
                .setPathinvoicedtlId(patientTestResult.getPathinvoicedtlId())
                .setInvoicedtlId(patientTestResult.getInvoicedtlId())
                .setLabId(patientTestResult.getLabId())
                .setItemId(patientTestResult.getItemId())
                .setAnalyzerId(patientTestResult.getAnalyzerId())
                .setTestAttributeId(patientTestResult.getTestAttributeId())
                .setAttributeSerialNo(patientTestResult.getAttributeSerialNo())
                .setAttributeName(patientTestResult.getAttributeName())
                .setMachineAttribute(patientTestResult.getMachineAttribute())
                .setReportText(patientTestResult.getReportText())
                .setResult(patientTestResult.getResult())
                .setResult1(patientTestResult.getResult1())
                .setResult2(patientTestResult.getResult2())
                .setResult3(patientTestResult.getResult3())
                .setComments(patientTestResult.getComments())
                .setNote(patientTestResult.getNote())
                .setInterpretation(patientTestResult.getInterpretation())
                .setPlainText(patientTestResult.getPlainText())
                .setUnit(patientTestResult.getUnit())
                .setTestGroupId(patientTestResult.getTestGroupId())
                .setGroupTxt(patientTestResult.getGroupTxt())
                .setReferencevalueId(patientTestResult.getReferencevalueId())
                .setReferencevalue(patientTestResult.getReferencevalue())
                .setTestMethod(patientTestResult.getTestMethod())
                .setShowInd(patientTestResult.getShowInd())
                .setResultType(patientTestResult.getResultType())
                .setMachineInt(patientTestResult.getMachineInt())
                .setMachineValArrived(patientTestResult.getMachineValArrived())
                .setMacResArrOn(patientTestResult.getMacResArrOn())
                .setMacResDone(patientTestResult.getMacResDone())
                .setOriginalResult(patientTestResult.getOriginalResult())
                .setRepeatQty(patientTestResult.getRepeatQty());
    }

    public static List<PatientTestResultDto> toPatientTestResultDtoList(List<PatientTestResult> patientTestResultList, List<PatientTestResultDto> patientTestResultDtoList) {
        patientTestResultList.forEach(testSample -> {
            patientTestResultDtoList.add(toPatientTestResultDto(testSample, new PatientTestResultDto()));
        });
        return patientTestResultDtoList;
    }

    public static Page<PatientTestResultDto> toTestSampleDtoPage(Page<PatientTestResult> patientTestResults, Pageable pageable) {
        List<PatientTestResultDto> patientTestResultDtoArrayList = new ArrayList<>();
        return new PageImpl<>(toPatientTestResultDtoList(patientTestResults.getContent(), patientTestResultDtoArrayList), pageable, patientTestResults.getTotalElements());
    }

    public static PatientTestResult toPatientTestResult(PatientTestResult patientTestResult, PatientTestDetailForResultProjection patientTestDetailForResultProjection) {
        return patientTestResult.setInvoiceId(patientTestResult.getInvoiceId())
                .setInvoicedtlId(patientTestDetailForResultProjection.getInvoiceDtlId())
                .setAnalyzerId(patientTestDetailForResultProjection.getAnalyzerId())
                .setAttributeName(patientTestDetailForResultProjection.getTestItemAttributeName())
                .setAttributeSerialNo(patientTestDetailForResultProjection.getTestItemAttributeSerialNo())
                .setTestItemAttributeGroup(new TestItemAttributeGroup().setId(patientTestDetailForResultProjection.getAttributeGroupId()))
                .setPatientTestDetail(new PatientTestDetail().setId(patientTestDetailForResultProjection.getPatientTestDetailId()))
                .setAttributeGroupSerialNo(patientTestDetailForResultProjection.getAttributeGroupSerialNo())
                .setReferencevalueId(patientTestDetailForResultProjection.getReferenceID())
                .setUnit(patientTestDetailForResultProjection.getMeasurementUnit())
                .setTestGroupId(patientTestDetailForResultProjection.getTestGroupId())
                .setNormalRange(patientTestDetailForResultProjection.getReferenceValue())
                .setShowInd(patientTestDetailForResultProjection.getShowInd())
                .setTestItemAttributeId(patientTestDetailForResultProjection.getTestItemAttributeId())
                .setTestItem(new TestItem().setId(patientTestDetailForResultProjection.getTestItemId()))
                .setTestTemplateId(patientTestDetailForResultProjection.getTestTemplateId())
                .setMachineAttribute(patientTestDetailForResultProjection.getMachineAttribute());

    }

    public static List<PatientTestResult> toPatientTestResultList(List<PatientTestResult> patientTestResultList, List<PatientTestDetailForResultProjection> patientTestDetailForResultProjections) {
        patientTestDetailForResultProjections.forEach(patientTestDetailForResultProjection -> {
            patientTestResultList.add(toPatientTestResult(new PatientTestResult(), patientTestDetailForResultProjection));
        });
        return patientTestResultList;
    }

    public static PatientTestResultLog toPatientTestResultLog(PatientTestResultLog patientTestResultLog, PatientTestResult patientTestResult) {
        return patientTestResultLog.setId(patientTestResult.getId())
                .setTestResult(patientTestResult.getTestResult())
                .setPathinvoicedtlId(patientTestResult.getPathinvoicedtlId())
                .setInvoicedtlId(patientTestResult.getInvoicedtlId())
                .setLabId(patientTestResult.getLabId())
                .setItemId(patientTestResult.getItemId())
                .setAnalyzerId(patientTestResult.getAnalyzerId())
                .setTestAttributeId(patientTestResult.getTestAttributeId())
                .setAttributeSerialNo(patientTestResult.getAttributeSerialNo())
                .setAttributeName(patientTestResult.getAttributeName())
                .setMachineAttribute(patientTestResult.getMachineAttribute())
                .setReportText(patientTestResult.getReportText())
                .setResult(patientTestResult.getResult())
                .setResult1(patientTestResult.getResult1())
                .setResult2(patientTestResult.getResult2())
                .setResult3(patientTestResult.getResult3())
                .setComments(patientTestResult.getComments())
                .setNote(patientTestResult.getNote())
                .setInterpretation(patientTestResult.getInterpretation())
                .setPlainText(patientTestResult.getPlainText())
                .setUnit(patientTestResult.getUnit())
                .setTestGroupId(patientTestResult.getTestGroupId())
                .setGroupTxt(patientTestResult.getGroupTxt())
                .setReferencevalueId(patientTestResult.getReferencevalueId())
                .setReferencevalue(patientTestResult.getReferencevalue())
                .setTestMethod(patientTestResult.getTestMethod())
                .setShowInRep(patientTestResult.getShowInRep())
                .setShowInd(patientTestResult.getShowInd())
                .setResultType(patientTestResult.getResultType())
                .setMachineInt(patientTestResult.getMachineInt())
                .setMachineValArrived(patientTestResult.getMachineValArrived())
                .setMacResArrOn(patientTestResult.getMacResArrOn())
                .setMacResDone(patientTestResult.getMacResDone())
                .setOriginalResult(patientTestResult.getOriginalResult())
                .setRepeatQty(patientTestResult.getRepeatQty())
                .setLogCreatedAt(LocalDateTime.now());
    }

    public static List<PatientTestResultLog> toPatientTestResultLogList(List<PatientTestResultLog> patientTestResultLogList, List<PatientTestResult> patientTestResultList) {
        patientTestResultList.forEach(patientTestResult -> {
            patientTestResultLogList.add(toPatientTestResultLog(new PatientTestResultLog(), patientTestResult));
        });
        return patientTestResultLogList;
    }
}
