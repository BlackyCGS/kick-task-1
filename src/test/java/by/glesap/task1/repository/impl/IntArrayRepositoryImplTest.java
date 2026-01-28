package by.glesap.task1.repository.impl;

import by.glesap.task1.comparator.IntArrayIdComparator;
import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.repository.IntArrayRepository;
import by.glesap.task1.specification.impl.FindAllSpecification;
import by.glesap.task1.specification.impl.FindByUUIDSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IntArrayRepositoryImplTest {

  private IntArrayRepository repository;
  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @BeforeEach
  void setUp() throws IntArrayException {
    repository = IntArrayRepositoryImpl.getInstance();
    clearRepository();
  }

  @Test
  void givenIntArray_whenSave_thenRepositoryContainsIt() throws IntArrayException {
    IntArray array = factory.createEmptyIntArray(5);
    repository.save(array);
    IntArray repositoryArray =
            repository.find(new FindByUUIDSpecification(array.getUuid())).getFirst();
    assertEquals(array, repositoryArray);
  }

  @Test
  void givenRepository_whenRemove_thenRepositoryDoesNotContainIt() throws IntArrayException {
    IntArray array = factory.createEmptyIntArray(5);
    repository.save(array);
    assertEquals(array, repository.find(new FindByUUIDSpecification(array.getUuid())).getFirst());
    repository.remove(array);
    assertEquals(0, repository.find(new FindByUUIDSpecification(array.getUuid())).size());
  }

  @Test
  void givenRepository_whenFindAll_thenListContainsAll() throws IntArrayException {
    List<IntArray> arrays = new ArrayList<>();
    for (int i = 0; i < 5; i++) {
      IntArray array = factory.createEmptyIntArray(i);
      arrays.add(array);
      repository.save(array);
    }
    List<IntArray> repositoryArrays = repository.find(new FindAllSpecification());
    for (int i = 0; i < 5; i++) {
      assertEquals(arrays.get(i), repositoryArrays.get(i));
    }
  }

  @Test
  void givenRepository_whenSort_thenListIsSorted() throws IntArrayException {
    List<IntArray> arrays = new ArrayList<>();
    for (int i = 0; i < 5; i++) {
      arrays.add(factory.createEmptyIntArray(i));
      repository.save(arrays.get(i));
    }
    arrays.sort(new IntArrayIdComparator());
    List<IntArray> repositoryArrays = repository.sort(new IntArrayIdComparator());
    for (int i = 0; i < 5; i++) {
      assertEquals(arrays.get(i), repositoryArrays.get(i));
    }
  }

  void clearRepository() throws IntArrayException {
    List<IntArray> arrays = repository.find(new FindAllSpecification());

    for (IntArray array : arrays) {
      repository.remove(array);
    }
  }

}
