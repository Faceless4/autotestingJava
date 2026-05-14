package com.Logic;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RectangleCheckerTest {

    @ParameterizedTest
    @CsvSource({
            "1, 1, INSIDE",
            "-1, 2, INSIDE",
            "2, -3, INSIDE",

            "-4, 1, OUTSIDE",
            "4, -2, OUTSIDE",
            "1, -5, OUTSIDE",
            "-2, 5, OUTSIDE",

            "-3, 1, VERTICAL_BORDER",
            "3, -2, VERTICAL_BORDER",

            "1, -4, HORIZONTAL_BORDER",
            "-2, 4, HORIZONTAL_BORDER",

            "-3, -4, CORNER",
            "-3, 4, CORNER",
            "3, -4, CORNER",
            "3, 4, CORNER",

            "2147483647, 1, OUTSIDE",
            "-2147483648, 1, OUTSIDE",
            "1, 2147483647, OUTSIDE",
            "1, -2147483648, OUTSIDE"
    })
    void testCheck(int x, int y, RectanglePosition expected) {
        assertEquals(expected, RectangleChecker.check(x, y));
    }
}