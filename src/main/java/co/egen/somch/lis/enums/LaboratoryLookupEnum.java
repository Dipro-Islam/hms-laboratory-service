package co.egen.somch.lis.enums;

import org.javatuples.Pair;
import java.util.ArrayList;
import java.util.List;

/** instruction: if update this please update the value in Frontend enum as well */
public enum LaboratoryLookupEnum {

  MICROBIOLOGY_GROWTH("Growth"),
  MICROBIOLOGY_NO_GROWTH("No Growth"),
  MICROBIOLOGY_BOTH("Both"),
  ORGANISM_VALUE("ORGANISM VALUE"),
  ORGANISM_UNIT("ORGANISM UNIT");
//  INCUBATION("Incubation");

  private final String value;

  LaboratoryLookupEnum(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }

  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (LaboratoryLookupEnum item : LaboratoryLookupEnum.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }

}
