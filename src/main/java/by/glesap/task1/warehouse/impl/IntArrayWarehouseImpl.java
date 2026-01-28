package by.glesap.task1.warehouse.impl;

import by.glesap.task1.entity.IntArrayData;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class IntArrayWarehouseImpl implements IntArrayWarehouse {

  private static final Logger logger = LoggerFactory.getLogger(IntArrayWarehouseImpl.class);
  private static IntArrayWarehouse instance;
  private final Map<UUID, IntArrayData> storage = new HashMap<>();

  public static IntArrayWarehouse getInstance() {
    if (instance == null) {
      instance = new IntArrayWarehouseImpl();
      logger.info("IntArrayWarehouse.getInstance(). Instance created");
    }
    logger.info("IntArrayWarehouse.getInstance()");
    return instance;
  }

  @Override
  public void put(UUID uuid, IntArrayData intArrayData) {
    storage.put(uuid, intArrayData);
    logger.info("IntArrayWarehouse.put(). UUID: {}", uuid);
  }

  @Override
  public void remove(UUID uuid) {
    storage.remove(uuid);
    logger.info("IntArrayWarehouse.remove(). UUID: {}", uuid);
  }

  @Override
  public IntArrayData get(UUID uuid) {
    logger.info("IntArrayWarehouse.get(). UUID: {}", uuid);
    return storage.get(uuid);
  }
}
