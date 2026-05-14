package com.Logic;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class RectangleInputParserTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "abc",
            "a",
            "!",
            "1.5",
            "",
            "2147483648",
            "-2147483649"
    })
    void shouldRejectInvalidIntegerValues(String value) {
        assertThrows(NumberFormatException.class, () -> RectangleInputParser.parseCoordinate(value));
    }
}