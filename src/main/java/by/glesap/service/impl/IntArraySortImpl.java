package by.glesap.service.impl;

import by.glesap.entity.IntArray;
import by.glesap.service.IntArraySort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IntArraySortImpl implements IntArraySort {

    Logger logger = LoggerFactory.getLogger(IntArraySortImpl.class);

    @Override
    public void bubbleSort(IntArray array) {
        logger.info("bubbleSort(IntArray array) called");
        int tmp;
        for (int i = 0; i < array.getSize() - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < array.getSize() - i - 1; j++) {
                if (array.get(j) > array.get(j + 1)) {
                    swapped = true;
                    tmp = array.get(j);
                    array.set(j, array.get(j + 1));
                    array.set(j + 1, tmp);
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    @Override
    public void selectionSort(IntArray array) {
        logger.info("selectionSort(IntArray array) called");
        for (int i = 1; i < array.getSize(); i++) {
            int key = array.get(i);
            int j = i - 1;
            while (j >= 0 && array.get(j) > key) {
                array.set(j + 1, array.get(j));
                j -= 1;
            }
            array.set(j + 1, key);
        }
    }
}
