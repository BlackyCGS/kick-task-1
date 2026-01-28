package by.glesap.task1.comparator;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Comparator;

public class IntArrayFirstElementComparator implements Comparator<IntArray> {

  private static final Logger logger =
          LoggerFactory.getLogger(IntArrayFirstElementComparator.class);

  @Override
  public int compare(IntArray array1, IntArray array2) {
    if (array1.getSize() == 0 || array2.getSize() == 0) {
      return 0;
    }
    try {
      final Integer firstElement1 = array1.get(0);
      final Integer firstElement2 = array2.get(0);
      return firstElement1.compareTo(firstElement2);
    }
    catch (IntArrayException e) {
      logger.error("Error encountered inside of comparator: {}", e.getMessage());
      return 0;
    }
  }
}
