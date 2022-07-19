package co.egen.somch.lis.enums;

public enum DepartmentName {
    HAEMATOLOGY("Hematology"),
    SEROLOGY("Serology"),
    BIOCHEMISTRY("Biochemistry"),
    IMMUNOLOGY("Immunology");

    private final String value;

    DepartmentName(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
