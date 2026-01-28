package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.entity.IntArrayData;
import by.glesap.task1.specification.Specification;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import by.glesap.task1.warehouse.impl.IntArrayWarehouseImpl;

import java.util.UUID;

public class FindByMaxEqualSpecification implements Specification {

  private final Integer max;

  public FindByMaxEqualSpecification(final Integer max) {
    this.max = max;
  }

  @Override
  public boolean matches(IntArray intArray) {
    final IntArrayWarehouse intArrayWarehouse = IntArrayWarehouseImpl.getInstance();
    final UUID uuid = intArray.getUuid();
    IntArrayData intArrayData = intArrayWarehouse.get(uuid);
    if (intArrayData.max() == null) {
      return false;
    }
    return intArrayData.max().equals(max);
  }
}
