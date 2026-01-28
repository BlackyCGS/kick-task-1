package by.glesap.task1.service;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;

import java.util.Optional;

public interface IntArrayOperation {

  Optional<Integer> findMin(IntArray array) throws IntArrayException;

  Optional<Integer> findMax(IntArray array) throws IntArrayException;

  Optional<Double> findSum(IntArray array) throws IntArrayException;

  Optional<Float> findAvg(IntArray array) throws IntArrayException;
}
