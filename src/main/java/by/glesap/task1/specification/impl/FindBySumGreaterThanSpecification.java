package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.entity.IntArrayData;
import by.glesap.task1.specification.Specification;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import by.glesap.task1.warehouse.impl.IntArrayWarehouseImpl;

import java.util.UUID;

public class FindBySumGreaterThanSpecification implements Specification {

  private final Double sum;

  public FindBySumGreaterThanSpecification(final Double sum) {
    this.sum = sum;
  }

  @Override
  public boolean matches(IntArray intArray) {
    IntArrayWarehouse intArrayWarehouse = IntArrayWarehouseImpl.getInstance();
    final UUID uuid = intArray.getUuid();
    final IntArrayData intArrayData = intArrayWarehouse.get(uuid);
    if (intArrayData.sum() == null) {
      return false;
    }
    return intArrayData.sum() > sum;
  }
}
