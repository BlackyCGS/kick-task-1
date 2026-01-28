package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.specification.Specification;

import java.util.UUID;

public class FindByUUIDSpecification implements Specification {
  private final UUID uuid;

  public FindByUUIDSpecification(final UUID uuid) {
    this.uuid = uuid;
  }


  @Override
  public boolean matches(IntArray intArray) {
    return intArray.getUuid().equals(uuid);
  }
}
