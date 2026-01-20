package by.glesap.entity;

import by.glesap.exception.IntArrayException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IntArray {

    private final Logger logger = LoggerFactory.getLogger(IntArray.class);
    private final int[] array;
    private final int size;

    public IntArray(int size) {
        this.array = new int[size];
        this.size = size;
        logger.info("IntArray created. Size: {} ", size);
    }

    public IntArray(int[] array) {
        this.array = array;
        this.size = array.length;
        logger.info("IntArray created and initialized. Size: {} ", array.length);
    }

    public int getSize() {
        logger.info("IntArray getSize");
        return size;
    }

    public int get(int idx) {
        if (this.isOutOfBounds(idx)) {
            logger.error("IntArray get index is out of bounds");
            throw new IntArrayException("Out of bounds");
        }
        return array[idx];
    }

    public void set(int idx, int val) {
        if (this.isOutOfBounds(idx)) {
            logger.error("IntArray set index is out of bounds");
            throw new IntArrayException("Out of bounds");
        }
        array[idx] = val;
    }

    private boolean isOutOfBounds(int idx) {
        return !(idx >= 0 && idx < size);
    }



}
