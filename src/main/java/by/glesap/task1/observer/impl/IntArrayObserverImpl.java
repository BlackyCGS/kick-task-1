package by.glesap.task1.observer.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.entity.IntArrayData;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.observer.IntArrayObserver;
import by.glesap.task1.service.IntArrayOperation;
import by.glesap.task1.service.impl.IntArrayOperationImpl;
import by.glesap.task1.warehouse.IntArrayWarehouse;
import by.glesap.task1.warehouse.impl.IntArrayWarehouseImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;


public class IntArrayObserverImpl implements IntArrayObserver {

  private static final Logger logger =
          LoggerFactory.getLogger(IntArrayObserverImpl.class);

  @Override
  public void update(IntArray array) {
    logger.info("IntArrayObserverImpl.update(IntArray)");
    IntArrayOperation operation = new IntArrayOperationImpl();
    try {
      Optional<Integer> minOptional = operation.findMin(array);
      Integer min = null;
      if (minOptional.isPresent()) {
        min = minOptional.get();
      }
      Optional<Integer> maxOptional = operation.findMax(array);
      Integer max = null;
      if (maxOptional.isPresent()) {
        max = maxOptional.get();
      }
      Optional<Double> sumOptional = operation.findSum(array);
      Double sum = null;
      if (sumOptional.isPresent()) {
        sum = sumOptional.get();
      }
      Optional<Float> avgOptional = operation.findAvg(array);
      Float avg = null;
      if (avgOptional.isPresent()) {
        avg = avgOptional.get();
      }
      IntArrayData data = new IntArrayData(min, max, sum, avg);
      IntArrayWarehouse warehouse = IntArrayWarehouseImpl.getInstance();
      warehouse.put(array.getUuid(), data);
    }
    catch (IntArrayException e) {
      logger.error(e.getMessage());
    }



  }

}
