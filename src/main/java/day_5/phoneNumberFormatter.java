package day_5;


import java.util.Scanner;

public class phoneNumberFormatter {

    public static String numberFormatter(String input){
        StringBuilder builder = new StringBuilder();

        for (char i : input.toCharArray()){
            if (Character.isDigit(i)){
                builder.append(i);
            }
        }
        return builder.toString();
    }

    public static void main(String[] args) {

        while (true){
            System.out.println("=== Phone Number Formatter ===");
            System.out.println("Enter phone number: ");
            Scanner scanner = new Scanner(System.in);
            String numberInput = scanner.nextLine();
            String formattedNumber = numberFormatter(numberInput);

            if (formattedNumber.length() != 10){
                System.out.println("Error: Invalid phone number. Must be 10 digits.");
            }
            else {
                System.out.println(
                        "(".concat(formattedNumber.substring(0,3))
                                .concat(") ")
                                .concat(formattedNumber.substring(3,6))
                                .concat("-")
                                .concat(formattedNumber.substring(6,10))
                );
            }
        }


    }
}
