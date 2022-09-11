package co.egen.somch.lis.enums;

public enum PathologyReportName {
    HAEMATOLOGY("haematology"),
    SEROLOGY("serology"),
    BIOCHEMISTRY("biochemistry"),
    IMMUNOLOGY("immunology"),
    MICROBIOLOGY("microbiology");

    private final String value;

    PathologyReportName(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
