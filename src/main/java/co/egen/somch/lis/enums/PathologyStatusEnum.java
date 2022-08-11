package co.egen.somch.lis.enums;

public enum PathologyStatusEnum {

    PENDING(0),
    SAMPLE_COLLECTION(1),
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
