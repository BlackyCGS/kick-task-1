package by.glesap.task1.util;

import org.junit.jupiter.api.RepeatedTest;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UUIDVersion1GeneratorTest {

  @RepeatedTest(5)
  void givenUUIDVersion1Generator_whenGenerateUUID_thenGenerateUniqueUUIDsRepeatedly() {
    int count = 5000;
    Set<UUID> uuids = new HashSet<>();

    for (int i = 0; i < count; i++) {
      uuids.add(UUIDVersion1Generator.generateType1UUID());
    }

    assertEquals(count, uuids.size());
  }
}

