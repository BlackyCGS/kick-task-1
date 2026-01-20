package by.glesap.validator.impl;

import by.glesap.validator.ArrayValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayValidatorImplTest {

    private ArrayValidator arrayValidator;

    @BeforeEach
    void setUp() {
        arrayValidator = new ArrayValidatorImpl();
    }

    @Test
    void givenValidArray_whenIsSizeValid_thenReturnTrue() {
        int size = 5;
        int[] array = new int[size];
        assertTrue(arrayValidator.isSizeValid(array));
    }

    @Test
    void givenValidArray_whenIsArrayValid_thenReturnTrue() {
        int size = 5;
        int[] array = new int[size];
        assertTrue(arrayValidator.isArrayValid(array));
    }

    @Test
    void givenNullArray_whenIsArrayValid_thenReturnFalse() {
        assertFalse(arrayValidator.isArrayValid(null));
    }

    @Test
    void givenEmptyArray_whenIsSizeValid_thenReturnFalse() {
        assertFalse(arrayValidator.isSizeValid(new int[0]));
    }


}
