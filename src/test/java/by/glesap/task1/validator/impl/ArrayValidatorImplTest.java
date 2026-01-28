package by.glesap.task1.validator.impl;

import by.glesap.task1.validator.ArrayValidator;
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
    void givenValidArray_whenIsArrayValid_thenReturnTrue() {
        int size = 5;
        int[] array = new int[size];
        assertTrue(arrayValidator.isArrayValid(array));
    }

    @Test
    void givenNullArray_whenIsArrayValid_thenReturnFalse() {
        assertFalse(arrayValidator.isArrayValid(null));
    }



}
