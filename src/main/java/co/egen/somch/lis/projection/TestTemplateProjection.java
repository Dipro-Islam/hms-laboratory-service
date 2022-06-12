package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;

public class TestTemplateProjection {
    private String id;

    private String templateName;

    private String templateDescription;

    private String resultEntryForm;

    private String reportPrintFile;

    private String reportTitle;

    private String testMethod;

    private String interpretation;

    private String reportComment;

    @QueryProjection
    public TestTemplateProjection(String id, String templateName, String templateDescription, String resultEntryForm, String reportPrintFile, String reportTitle, String testMethod, String interpretation, String reportComment) {
        this.id = id;
        this.templateName = templateName;
        this.templateDescription = templateDescription;
        this.resultEntryForm = resultEntryForm;
        this.reportPrintFile = reportPrintFile;
        this.reportTitle = reportTitle;
        this.testMethod = testMethod;
        this.interpretation = interpretation;
        this.reportComment = reportComment;
    }

    @QueryProjection
    public TestTemplateProjection(String templateName, String templateDescription, String resultEntryForm, String reportPrintFile, String reportTitle, String testMethod, String interpretation, String reportComment) {
        this.templateName = templateName;
        this.templateDescription = templateDescription;
        this.resultEntryForm = resultEntryForm;
        this.reportPrintFile = reportPrintFile;
        this.reportTitle = reportTitle;
        this.testMethod = testMethod;
        this.interpretation = interpretation;
        this.reportComment = reportComment;
    }
}
