package by.glesap.task1.entity;

import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.observer.IntArrayObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;
import java.util.UUID;

import static by.glesap.task1.util.UUIDVersion1Generator.generateType1UUID;

public class IntArray {

  private static final Logger logger = LoggerFactory.getLogger(IntArray.class);
  private final UUID uuid;
  private final int[] array;
  private IntArrayObserver observer;

  public IntArray(int size) {
    uuid = generateType1UUID();
    this.array = new int[size];
    logger.info("IntArray created. Size: {} ", size);
  }

  public IntArray(int[] array) {
    uuid = generateType1UUID();
    int[] arrayCopy = new int[array.length];
    System.arraycopy(array, 0, arrayCopy, 0, array.length);
    this.array = arrayCopy;
    logger.info("IntArray created and initialized. Size: {} ", array.length);
  }

  public IntArray(IntArray intArray) {
    this.uuid = intArray.getUuid();
    int[] arrayCopy = new int[intArray.getSize()];
    System.arraycopy(intArray.array, 0, arrayCopy, 0, intArray.getSize());
    this.array = arrayCopy;
    this.observer = null;
  }

  public int getSize() {
    logger.info("IntArray getSize");
    return array.length;
  }

  public UUID getUuid() {
    logger.info("IntArray getUuid");
    return uuid;
  }

  public int get(int idx) throws IntArrayException {
    if (this.isOutOfBounds(idx)) {
      logger.error("IntArray get index is out of bounds");
      throw new IntArrayException("Out of bounds");
    }
    return array[idx];
  }

  public void set(int idx, int val) throws IntArrayException {
    if (this.isOutOfBounds(idx)) {
      logger.error("IntArray set index is out of bounds");
      throw new IntArrayException("Out of bounds");
    }
    array[idx] = val;
    this.notifyObserver();
  }

  public void addObserver(final IntArrayObserver observer) {
    this.observer = observer;
    notifyObserver();
  }

  private boolean isOutOfBounds(int idx) {
    return !(idx >= 0 && idx < array.length);
  }

  private void notifyObserver() {
    if (this.observer != null) {
      this.observer.update(this);
    }
  }

  @Override
  public int hashCode() {
    return Arrays.hashCode(this.array);
  }

  @Override
  public boolean equals(Object obj) {
    if (obj instanceof IntArray other) {
      return Arrays.equals(this.array, other.array);
    }
    return false;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < this.array.length; i++) {
      sb.append(array[i]);
      if (i != this.array.length - 1) {
        sb.append(", ");
      }
    }
    return sb.toString();
  }

}
