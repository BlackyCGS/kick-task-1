package by.glesap.task1.factory;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;

public interface IntArrayFactory {

  IntArray createEmptyIntArray(int size);

  IntArray createIntArray(int[] array) throws IntArrayFactoryIllegalArgumentsException;

  IntArray createIntArrayWithSizeLimit(int[] array, int size) throws IntArrayFactoryIllegalArgumentsException;

}
