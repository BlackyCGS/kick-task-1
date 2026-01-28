package by.glesap.task1.repository.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.observer.IntArrayObserver;
import by.glesap.task1.observer.impl.IntArrayObserverImpl;
import by.glesap.task1.repository.IntArrayRepository;
import by.glesap.task1.specification.Specification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class IntArrayRepositoryImpl implements IntArrayRepository {

  private static final Logger logger = LoggerFactory.getLogger(IntArrayRepositoryImpl.class);
  private static IntArrayRepository instance;
  private final List<IntArray> intArrays = new ArrayList<>();

  public static IntArrayRepository getInstance() {
    if (instance == null) {
      instance = new IntArrayRepositoryImpl();
    }
    return instance;
  }

  @Override
  public void save(IntArray intArray) {
    intArray = new IntArray(intArray);
    UUID arrayUUID = intArray.getUuid();
    IntArray existing = intArrays.stream()
            .filter(i -> arrayUUID.equals(i.getUuid()))
            .findFirst()
            .orElse(null);
    IntArrayObserver observer = new IntArrayObserverImpl();
    intArray.addObserver(observer);
    if (existing == null) {
      logger.info("IntArrayRepositoryImpl.save(): adding new intArray with uuid: {}", arrayUUID);
      intArrays.add(intArray);
    }
    else {
      logger.info("IntArrayRepositoryImpl.save(): replacing intArray with uuid: {}", arrayUUID);
      int index = intArrays.indexOf(existing);
      intArrays.set(index, intArray);
    }
  }

  @Override
  public void remove(IntArray intArray) {
    UUID arrayUUID = intArray.getUuid();
    IntArray existing = intArrays.stream()
            .filter(i -> arrayUUID.equals(i.getUuid()))
            .findFirst()
            .orElse(null);
    if (existing == null) {
      logger.info("IntArrayRepositoryImpl.remove(): int array with uuid {} does not " +
              "exists " +
              "in " +
              "repository", arrayUUID);
    }
    else {
      intArrays.remove(existing);
      logger.info("IntArrayRepositoryImpl.remove(): removed intArray with uuid {} from " +
              "repository", arrayUUID);
    }
  }

  @Override
  public List<IntArray> find(Specification specification) {
    logger.info("IntArrayRepositoryImpl.find()");
    return intArrays.stream()
            .filter(specification::matches)
            .map(IntArray::new)
            .toList();
  }

  @Override
  public List<IntArray> sort(Comparator<IntArray> comparator) {
    logger.info("IntArrayRepositoryImpl.sort()");
    return intArrays
            .stream()
            .sorted(comparator)
            .toList();
  }
}
