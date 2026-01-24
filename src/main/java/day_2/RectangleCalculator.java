package day_2;

import java.util.Scanner;

public class RectangleCalculator {

    private static double calculateArea(double num1, double num2){
        return num1 * num2;
    }

    private static double calculatePerimeter(double num1, double num2){
        return 2 * (num1 + num2);
    }

    public static void main(String[] args) {
        // Declare variables for length and width
        // Calculate area and perimeter
        // Display the results
        Scanner input = new Scanner(System.in);
        double length = input.nextDouble();
        input.nextLine();
        double width = input.nextDouble();

        System.out.println("Rectangle Calculator");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea(length, width));
        System.out.println("Perimeter: " + calculatePerimeter(length, width));
    }
}
