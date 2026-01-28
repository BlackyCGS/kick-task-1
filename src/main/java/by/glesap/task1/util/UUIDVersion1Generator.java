package by.glesap.task1.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;
import java.util.UUID;

public class UUIDVersion1Generator {

  private static final Logger logger = LoggerFactory.getLogger(UUIDVersion1Generator.class);
  private static final Random RANDOM = new Random(System.currentTimeMillis());
  private UUIDVersion1Generator() {
    /*Default Constructor*/
  }

  private static long get64LeastSignificantBitsForVersion1() {

    long random63BitLong = RANDOM.nextLong() & 0x3FFFFFFFFFFFFFFFL;
    long variant3BitFlag = 0x8000000000000000L;
    return random63BitLong | variant3BitFlag;
  }

  private static long get64MostSignificantBitsForVersion1() {
    final long currentTimeMillis = System.currentTimeMillis();
    final long time_low = (currentTimeMillis & 0x0000_0000_FFFF_FFFFL) << 32;
    final long time_mid = ((currentTimeMillis >> 32) & 0xFFFF) << 16;
    final long version = 1 << 12;
    final long time_hi = ((currentTimeMillis >> 48) & 0x0FFF);
    return time_low | time_mid | version | time_hi;
  }

  public static UUID generateType1UUID() {
    long most64SigBits = get64MostSignificantBitsForVersion1();
    long least64SigBits = get64LeastSignificantBitsForVersion1();
    logger.info("UUID generated");
    return new UUID(most64SigBits, least64SigBits);
  }
}
