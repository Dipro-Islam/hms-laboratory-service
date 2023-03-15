package co.egen.somch.lis.enums;

public enum ReportTemplateEnum {

    // HEMATOLOGY
    // BIOCHEMISTRY   SEROLOGY
    // MICROBIOLOGY
    // BLOOD_BANK
    // IMMUNOLOGY ?
    HEMATOLOGY("Hematology"),
    SEROLOGY("Serology"),
    BIOCHEMISTRY("Biochemistry"),
    IMMUNOLOGY("Immunology"),
    MICROBIOLOGY("Microbiology"),
    BLOOD_BANK("Blood Bank"),
    PBF("Peripheral Blood Film"),
    HISTOPATHOLOGY("Histopathology");

    private final String value;

    ReportTemplateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
