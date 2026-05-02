package com.autotests;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = scanner.nextInt();

        System.out.print("Enter y: ");
        int y = scanner.nextInt();

        RectanglePosition result = RectangleChecker.check(x, y);

        System.out.println("Result: " + result);
    }
}