package co.egen.somch.lis.enums;

public enum StatusEnum {

    INITIALIZED("INITIALIZED"),
    PENDING("PENDING"),
    ENABLED("ENABLED"),
    DISABLED("DISABLED"),
    DELETED("DELETED"),
    SAVE_SUCCESSFULLY("Saved successfully!"),
    SAMPLE_RECEIVED("Sample Received!"),
    SAMPLE_RECOLLECT("Sample Recollect update!"),
    DATA_IS_NOT_FOUND("Data is not found!"),
    UPDATE_SUCCESSFULLY("Update successfully!"),
    ERROR("ERROR!"),
    ONLY_LAB_ID_IS_WORKING_HERE("Only lab id is working here!"),
    THIS_ITEM_IS_CANCELED("This item is canceled!"),
    NOT_CANCELED("0"),
    CANCELED("1");

    private final String value;

    StatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
		return value;
	}
	
}
