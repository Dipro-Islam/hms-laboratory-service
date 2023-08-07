package co.egen.somch.lis.enums;

public enum LisActionModeEnum {
  TEST_ORDER("TEST_ORDER"),
  TEST_RESULT("TEST_RESULT"),
  ALL("ALL");

  private final String value;

  LisActionModeEnum(String value) {
    this.value = value;
  }
}
