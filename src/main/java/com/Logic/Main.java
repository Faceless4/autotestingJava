package com.Logic;

import java.util.Scanner;

public class Main {

    static void main() {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Enter x: ");
            String xInput = scanner.nextLine();

            System.out.print("Enter y: ");
            String yInput = scanner.nextLine();

            int x = RectangleInputParser.parseCoordinate(xInput);
            int y = RectangleInputParser.parseCoordinate(yInput);

            RectanglePosition result = RectangleChecker.check(x, y);

            System.out.println("Result: " + result);

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Integer numbers are required.");

        }
    }
}