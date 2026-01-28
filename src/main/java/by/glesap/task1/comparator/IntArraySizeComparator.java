package by.glesap.task1.comparator;

import by.glesap.task1.entity.IntArray;

import java.util.Comparator;

public class IntArraySizeComparator implements Comparator<IntArray> {

  @Override
  public int compare(IntArray array1, IntArray array2) {
    final int size1 = array1.getSize();
    final int size2 = array2.getSize();
    return Integer.compare(size1, size2);
  }
}
