package by.glesap.task1.warehouse;

import by.glesap.task1.entity.IntArrayData;

import java.util.UUID;

public interface IntArrayWarehouse {

  void put(UUID uuid, IntArrayData intArrayData);

  void remove(UUID uuid);

  IntArrayData get(UUID uuid);
}
