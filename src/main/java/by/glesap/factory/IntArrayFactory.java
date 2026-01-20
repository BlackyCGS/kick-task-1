package by.glesap.factory;

import by.glesap.entity.IntArray;

public interface IntArrayFactory {

    public IntArray createIntArray(int size);

    public IntArray createIntArray(int[] array);

    public IntArray createIntArray(int[] array, int size);

}
