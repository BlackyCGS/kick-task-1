package by.glesap.task1.comparator;

import by.glesap.task1.entity.IntArray;

import java.util.Comparator;
import java.util.UUID;

public class IntArrayIdComparator implements Comparator<IntArray> {

  @Override
  public int compare(IntArray array1, IntArray array2) {
    final UUID uuid1 = array1.getUuid();
    final UUID uuid2 = array2.getUuid();
    return uuid1.compareTo(uuid2);
  }
}
