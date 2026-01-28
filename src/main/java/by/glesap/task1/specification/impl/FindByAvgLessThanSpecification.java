package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.entity.IntArrayData;
import by.glesap.task1.specification.Specification;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import by.glesap.task1.warehouse.impl.IntArrayWarehouseImpl;

import java.util.UUID;

public class FindByAvgLessThanSpecification implements Specification {

  private final Float avg;

  public FindByAvgLessThanSpecification(Float avg) {
    this.avg = avg;
  }

  @Override
  public boolean matches(final IntArray intArray) {
    final IntArrayWarehouse intArrayWarehouse = IntArrayWarehouseImpl.getInstance();
    final UUID uuid = intArray.getUuid();
    IntArrayData intArrayData = intArrayWarehouse.get(uuid);
    if (intArrayData.avg() == null) {
      return false;
    }
    return intArrayData.avg() < avg;
  }
}
