package co.egen.somch.lis.enums;

public enum PathologyStatusEnum {

    //(0=pending, 1=sample_collection, 2=sample_received, 3=result entry, 4=report verified,
    // 5= report finalized, 6= report addendum, 7=report_printed, 8=report_delivered)
    CANCELED("CANCELED"),
    PENDING("PENDING"), //sample pending
    SAMPLE_COLLECTION("SAMPLE_COLLECTION"),  //sample collected
    SAMPLE_RECEIVED("SAMPLE_RECEIVED"),
    RESULT_ENTRY("RESULT_ENTRY"),
    REPORT_VERIFIED("REPORT_VERIFIED"),
    REPORT_FINALIZED("REPORT_FINALIZED"),
    REPORT_ADDENDUM("REPORT_ADDENDUM"),
    REPORT_PRINTED("REPORT_PRINTED"),
    REPORT_RECEIVED("REPORT_RECEIVED"),
    REPORT_DELIVERED("REPORT_DELIVERED");

    private final String key;

    PathologyStatusEnum(String key){
        this.key=key;
    }

}
