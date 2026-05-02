package com.autotests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RectangleCheckerTest {

    @ParameterizedTest
    @CsvSource({
            "0, 0, INSIDE",
            "-4, 0, OUTSIDE",
            "4, 0, OUTSIDE",
            "0, -5, OUTSIDE",
            "0, 5, OUTSIDE",
            "-3, 0, VERTICAL_BORDER",
            "3, 0, VERTICAL_BORDER",
            "0, -4, HORIZONTAL_BORDER",
            "0, 4, HORIZONTAL_BORDER",
            "-3, -4, CORNER",
            "-3, 4, CORNER",
            "3, -4, CORNER",
            "3, 4, CORNER"
    })
    void testCheck(int x, int y, RectanglePosition expected) {
        assertEquals(expected, RectangleChecker.check(x, y));
    }
}