package by.glesap.service;

import by.glesap.entity.IntArray;
import by.glesap.exception.IntArrayException;

public interface IntArrayOperations {

    public int findMin(IntArray array);

    public int findMax(IntArray array);

    public double findSum(IntArray array);
}
