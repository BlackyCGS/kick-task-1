package by.glesap.service.impl;

import by.glesap.entity.IntArray;
import by.glesap.service.IntArrayOperations;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IntArrayOperationsImpl implements IntArrayOperations {

    Logger logger = LoggerFactory.getLogger(IntArrayOperationsImpl.class);

    @Override
    public int findMin(IntArray array) {
        logger.info("findMin(IntArray array) called");
        int min = array.get(0);
        for (int i = 1; i < array.getSize(); i++) {
            if (array.get(i) < min) {
                min = array.get(i);
            }
        }
        return min;
    }

    @Override
    public int findMax(IntArray array) {
        logger.info("findMax(IntArray array) called");
        int max = array.get(0);
        for (int i = 1; i < array.getSize(); i++) {
            if (array.get(i) > max) {
                max = array.get(i);
            }
        }
        return max;
    }

    @Override
    public double findSum(IntArray array) {
        logger.info("findSum(IntArray array) called");
        double sum = 0;
        for (int i = 0; i < array.getSize(); i++) {
            sum += array.get(i);
        }
        return sum;
    }
}
