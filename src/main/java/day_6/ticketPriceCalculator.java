package day_6;

import java.util.Scanner;

public class ticketPriceCalculator {

    private enum times {
        MORNING,
        AFTERNOON,
        EVENING
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Movie Ticket Calculator ===");
        boolean isAgeCorrect = false;
        boolean isTimeCorrect = false;
        times movieTime = null;
        double price = 0;

        while (!isAgeCorrect) {
            System.out.println("Enter your age: ");
            try {
                int age = Integer.parseInt(scanner.nextLine());
                isAgeCorrect = true;

                if (age < 12){
                    price = 5;
                }
                else if (age > 11 && age < 65){
                    price = 10;
                }
                else {
                    price = 7;
                }
            } catch (Exception e) {
                System.out.println("Number format is wrong!");
            }
        }

        while (!isTimeCorrect){
            System.out.println("Enter movie time (morning/afternoon/evening): ");
            String time = scanner.nextLine();
            time = time.toLowerCase();

            if (!time.equals("morning") && !time.equals("afternoon") && !time.equals("evening")){
                System.out.println("Invalid option");
            }

            else {
                isTimeCorrect = true;

                switch (time){
                    case "morning":
                        movieTime = times.MORNING;
                        break;

                    case "afternoon":
                        movieTime = times.AFTERNOON;
                        break;

                    case "evening":
                        movieTime = times.EVENING;
                }

            }
        }
        System.out.printf("Base price: $%.2f \n", price);

        if (movieTime.equals(times.MORNING)){
            System.out.printf("Morning discount: $%.2f \n", price * 0.2);
            System.out.printf("Final price: $%.2f" , price * 0.8);
        }
        else if (movieTime.equals(times.EVENING)){
            System.out.printf("Evening surcharge: $%.2f \n", price * 0.1);
            System.out.printf("Final price: $%.2f", price * 1.1);
        }
        else {
            System.out.printf("Final price: $%.2f", price * 1.0);
        }
    }
}
