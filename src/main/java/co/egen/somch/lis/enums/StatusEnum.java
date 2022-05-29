package co.egen.somch.lis.enums;

public enum StatusEnum {
	
	INITIALIZED("INITIALIZED"),
	PENDING("PENDING"),
	ENABLED("ENABLED"),
	DISABLED("DISABLED"),
	DELETED("DELETED"),
	SAVE_SUCCESSFULLY("Saved successfully!"),
	UPDATE_SUCCESSFULLY("Update successfully!"),
	ERROR("ERROR!");

	private final String value;
	
	StatusEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
	
}
