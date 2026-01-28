package by.glesap.task1.warehouse.impl;

import by.glesap.task1.entity.IntArrayData;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class IntArrayWarehouseImplTest {

  private IntArrayWarehouse warehouse = IntArrayWarehouseImpl.getInstance();
  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @Test
  void givenIntArrayData_whenPut_thenArrayDataExists() {
    IntArrayData data = new IntArrayData(1, 2, 3D, 4F);
    UUID uuid = UUID.randomUUID();
    warehouse.put(uuid, data);
    assertEquals(data, warehouse.get(uuid));
  }

  @Test
  void givenIntArrayData_whenRemove_thenArrayDataDoesNotExists() {
    IntArrayData data = new IntArrayData(1, 2, 3D, 4F);
    UUID uuid = UUID.randomUUID();
    warehouse.put(uuid, data);
    assertEquals(data, warehouse.get(uuid));
    warehouse.remove(uuid);
    assertNull(warehouse.get(uuid));
  }
}
