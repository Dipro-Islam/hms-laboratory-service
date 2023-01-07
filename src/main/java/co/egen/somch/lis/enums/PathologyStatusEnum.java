package co.egen.somch.lis.enums;

public enum PathologyStatusEnum {

    //(0=pending, 1=sample_collection, 2=sample_received, 3=result entry, 4=report verified,
    // 5= report finalized, 6= report addendum, 7=report_printed, 8=report_delivered)
    PENDING(0), //sample pending
    SAMPLE_COLLECTION(1),  //sample collected
    SAMPLE_RECEIVED(2),
    RESULT_ENTRY(3),
    REPORT_VERIFIED(4),
    REPORT_FINALIZED(5),
    REPORT_ADDENDUM(6),
    REPORT_PRINTED(7),
    REPORT_RECEIVED(8),
    REPORT_DELIVERED(9);

    private final Integer value;

    PathologyStatusEnum(Integer value){
        this.value=value;
    }

    public Integer getValue() {
        return value;
    }
}
