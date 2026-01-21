package by.glesap.validator.impl;

import by.glesap.validator.ArrayValidator;

public class ArrayValidatorImpl implements ArrayValidator {

    @Override
    public boolean isArrayValid(int[] array) {
        return array != null /*&& isSizeValid(array)*/;
    }

}
