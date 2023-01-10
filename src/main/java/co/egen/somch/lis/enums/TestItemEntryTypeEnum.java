package co.egen.somch.lis.enums;


public enum TestItemEntryTypeEnum {

    HEMATOLOGY("Hematology"),
    SEROLOGY("Serology"),
    BIOCHEMISTRY("Biochemistry"),
    IMMUNOLOGY("Immunology"),
    MICROBIOLOGY("Microbiology"),
    BLOOD_BANK("Blood Bank"),
    HISTOPATHOLOGY("Histopathology");

    private final String value;

    TestItemEntryTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
