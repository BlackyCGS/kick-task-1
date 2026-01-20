package by.glesap.service.impl;

import by.glesap.entity.IntArray;
import by.glesap.exception.IntArrayException;
import by.glesap.factory.IntArrayFactory;
import by.glesap.factory.impl.IntArrayFactoryImpl;
import by.glesap.service.IntArrayOperations;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntArrayOperationsImplTest {

    private IntArrayFactory intArrayFactory;
    private IntArray intArray;
    private IntArrayOperations intArrayOperations;
    private int sum;

    @BeforeEach
    void setUp() {
        intArrayFactory = new IntArrayFactoryImpl();
        sum = 0;
        int[] array = {10, -12, 26, 3, 2};
        for (int i = 0; i<array.length; i++) {
            sum += array[i];
        }
        intArray = intArrayFactory.createIntArray(array);
        intArrayOperations = new IntArrayOperationsImpl();
    }

    @AfterEach
    void tearDown() {
        intArray = null;
        intArrayFactory = null;
        intArrayOperations = null;
    }

    @Test
    void givenIntArray_whenFindMin_thenReturnMin() throws IntArrayException {
        assertEquals(-12, intArrayOperations.findMin(intArray));
    }

    @Test
    void givenIntArray_whenFindMax_thenReturnMax() throws IntArrayException {
        assertEquals(26, intArrayOperations.findMax(intArray));
    }

    @Test
    void givenIntArray_whenFindSum_thenReturnSum() throws IntArrayException {
        assertEquals(sum, intArrayOperations.findSum(intArray));
    }
}
