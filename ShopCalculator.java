import java.util.Scanner;

public class ShopCalculator {

    // Method to display menu
    public static void showMenu() {
        System.out.println("----- SHOP CALCULATOR -----");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("0. Exit");
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            showMenu();
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.println("Result = " + (num1 + num2));
                        break;
                    case 2:
                        System.out.println("Result = " + (num1 - num2));
                        break;
                    case 3:
                        System.out.println("Result = " + (num1 * num2));
                        break;
                    case 4:
                        if (num2 != 0) {
                            System.out.println("Result = " + (num1 / num2));
                        } else {
                            System.out.println("Error! Division by zero not allowed.");
                        }
                        break;
                }
            } else if (choice != 0) {
                System.out.println("Invalid choice! Please try again.");
            }

            System.out.println();
        } while (choice != 0);

        System.out.println("Calculator Closed. Thank you!");
        sc.close();
    }
}
