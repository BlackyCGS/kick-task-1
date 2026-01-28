package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.entity.IntArrayData;
import by.glesap.task1.specification.Specification;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import by.glesap.task1.warehouse.impl.IntArrayWarehouseImpl;

import java.util.UUID;

public class FindByMinEqualSpecification implements Specification {

  private final Integer min;

  public FindByMinEqualSpecification(final Integer min) {
    this.min = min;
  }


  @Override
  public boolean matches(IntArray intArray) {
    IntArrayWarehouse intArrayWarehouse = IntArrayWarehouseImpl.getInstance();
    final UUID uuid = intArray.getUuid();
    final IntArrayData intArrayData = intArrayWarehouse.get(uuid);
    if (intArrayData.min() == null) {
      return false;
    }
    return intArrayData.min().equals(min);
  }
}
