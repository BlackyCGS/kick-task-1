package by.glesap.parser.impl;

import by.glesap.parser.CustomIntParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomIntParserImplTest {
    CustomIntParser customIntParser;
    List<String> lines;
    int [][] nums;

    @BeforeEach
    void setUp() {
        customIntParser = new CustomIntParserImpl();
        lines = new ArrayList<>();
        lines.add("1; 2; 3");
        lines.add("1; 2; x3; 6..5; 77");
        lines.add("");
        lines.add("11; 2");
        nums = new int[][]{{1, 2, 3},{1, 2, 77}, {}, {11, 2}};
    }

    @Test
    void givenLines_whenParse_thenCorrect() {
        for (int i = 0; i < lines.size(); i++) {
           assertTrue(isArraysEqual(nums[i], customIntParser.parseIntArray(lines.get(i))));
        }
    }

    boolean isArraysEqual(int[] a, int[] b) {
        if (a == null || b == null) {
            return a == null && b == null;
        }
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}
