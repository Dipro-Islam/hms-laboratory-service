package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.entity.PatientTestResult;

public class PatientTestResultTransformService {

    public static PatientTestResult toPatientTestResult(PatientTestResult patientTestResult, PatientTestResultDto patientTestResultDto) {
        return patientTestResult.setId(patientTestResultDto.getId())
                .setPatientTestDetail(patientTestResultDto.getPatientTestDetail())
                .setPatientTestDetailId(patientTestResultDto.getPatientTestDetailId())
                .setTestTemplateId(patientTestResultDto.getTestTemplateId())
                .setTestTemplate(patientTestResultDto.getTestTemplate())
                .setTestItem(patientTestResultDto.getTestItem())
                .setTestItemId(patientTestResultDto.getTestItemId())
                .setTestItemAttribute(patientTestResultDto.getTestItemAttribute())
                .setTestItemAttributeId(patientTestResultDto.getTestItemAttributeId())
                .setAttributeGroupSerialNo(patientTestResultDto.getAttributeGroupSerialNo())
                .setTestItemAttributeGroup(patientTestResultDto.getTestItemAttributeGroup())
                .setAttributeGroupId(patientTestResultDto.getAttributeGroupId())
                .setTestResult(patientTestResultDto.getTestResult())
                .setLisTestResult(patientTestResultDto.getLisTestResult())
                .setResultUnit(patientTestResultDto.getResultUnit())
                .setTestMethod(patientTestResultDto.getTestMethod())
                .setInterpretation(patientTestResultDto.getInterpretation())
                .setReportComment(patientTestResultDto.getReportComment())
                .setShowInd(patientTestResultDto.getShowInd())
                .setHideResultInd(patientTestResultDto.getHideResultInd());
    }

    public static PatientTestResultDto toPatientTestResultDto(PatientTestResult patientTestResult, PatientTestResultDto patientTestResultDto) {
        return patientTestResultDto.setId(patientTestResult.getId())
                .setPatientTestDetail(patientTestResult.getPatientTestDetail())
                .setPatientTestDetailId(patientTestResult.getPatientTestDetailId())
                .setTestTemplateId(patientTestResult.getTestTemplateId())
                .setTestItemId(patientTestResult.getTestItemId())
                .setTestItemAttributeId(patientTestResult.getTestItemAttributeId())
                .setAttributeGroupSerialNo(patientTestResult.getAttributeGroupSerialNo())
                .setAttributeGroupId(patientTestResult.getAttributeGroupId())
                .setTestResult(patientTestResult.getTestResult())
                .setLisTestResult(patientTestResult.getLisTestResult())
                .setResultUnit(patientTestResult.getResultUnit())
                .setTestMethod(patientTestResult.getTestMethod())
                .setInterpretation(patientTestResult.getInterpretation())
                .setReportComment(patientTestResult.getReportComment())
                .setShowInd(patientTestResult.getShowInd())
                .setHideResultInd(patientTestResult.getHideResultInd());
    }
}
