package co.egen.somch.lis.enums;

import lombok.Getter;

@Getter
public enum DepartmentCategoryEnum {

    RADIOLOGY("Radiology"),
    PATHOLOGY("Pathology");

    private final String value;

    DepartmentCategoryEnum(String value) {
        this.value = value;
    }
}