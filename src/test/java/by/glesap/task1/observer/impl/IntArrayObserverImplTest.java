package by.glesap.task1.observer.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.service.IntArrayOperation;
import by.glesap.task1.service.impl.IntArrayOperationImpl;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import by.glesap.task1.warehouse.impl.IntArrayWarehouseImpl;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntArrayObserverImplTest {

  private final IntArrayWarehouse warehouse = IntArrayWarehouseImpl.getInstance();
  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @Test
  void givenIntArray_whenChange_thenwarehouseChanges() throws IntArrayException {
    IntArrayOperation operation = new IntArrayOperationImpl();
    IntArray array = factory.createEmptyIntArray(5);
    for (int i = 0; i < 5; i++) {
      array.set(i, i);
    }
    array.addObserver(new IntArrayObserverImpl());
    Integer min = null;
    Optional<Integer> minOptional = operation.findMin(array);
    if (minOptional.isPresent()) {
      min = minOptional.get();
    }
    assertEquals(min, warehouse.get(array.getUuid()).min());
    array.set(0, -1);
    minOptional = operation.findMin(array);
    if (minOptional.isPresent()) {
      min = minOptional.get();
    }
    assertEquals(min, warehouse.get(array.getUuid()).min());
  }
}
