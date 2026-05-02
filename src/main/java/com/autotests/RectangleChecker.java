package com.autotests;

public class RectangleChecker {

    public static final int MIN_X = -3;
    public static final int MAX_X = 3;
    public static final int MIN_Y = -4;
    public static final int MAX_Y = 4;

    public static boolean isInsideOrOnBorder(int x, int y) {
        return x >= MIN_X && x <= MAX_X && y >= MIN_Y && y <= MAX_Y;
    }

    public static boolean isCorner(int x, int y) {
        return (x == MIN_X || x == MAX_X) && (y == MIN_Y || y == MAX_Y);
    }

    public static boolean isVerticalBorder(int x, int y) {
        return (x == MIN_X || x == MAX_X) && y > MIN_Y && y < MAX_Y;
    }

    public static boolean isHorizontalBorder(int x, int y) {
        return x > MIN_X && x < MAX_X && (y == MIN_Y || y == MAX_Y);
    }

    public static RectanglePosition check(int x, int y) {
        if (!isInsideOrOnBorder(x, y)) {
            return RectanglePosition.OUTSIDE;
        }

        if (isCorner(x, y)) {
            return RectanglePosition.CORNER;
        }

        if (isVerticalBorder(x, y)) {
            return RectanglePosition.VERTICAL_BORDER;
        }

        if (isHorizontalBorder(x, y)) {
            return RectanglePosition.HORIZONTAL_BORDER;
        }

        return RectanglePosition.INSIDE;
    }
}