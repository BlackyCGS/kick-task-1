package by.glesap.task1.repository;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.specification.Specification;

import java.util.Comparator;
import java.util.List;

public interface IntArrayRepository {

  void save(final IntArray intArray) throws IntArrayException;

  void remove(final IntArray intArray) throws IntArrayException;

  List<IntArray> find(final Specification specification) throws IntArrayException;

  List<IntArray> sort(final Comparator<IntArray> comparator) throws IntArrayException;

}
