import java.util.Scanner;

public class RestaurantBilling {

    // Method to display menu
    public static void showMenu() {
        System.out.println("---------- MENU ----------");
        System.out.println("1. Paneer      - 200 Rs");
        System.out.println("2. Roti        - 20 Rs");
        System.out.println("3. Dal         - 150 Rs");
        System.out.println("4. Rice        - 100 Rs");
        System.out.println("5. Cold Drink  - 50 Rs");
        System.out.println("0. Exit and Generate Bill");
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get customer name
        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        int choice, quantity;
        int totalBill = 0;

        // Loop until customer exits
        do {
            showMenu();
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter quantity of Paneer: ");
                    quantity = sc.nextInt();
                    totalBill += 200 * quantity;
                    break;
                case 2:
                    System.out.print("Enter quantity of Roti: ");
                    quantity = sc.nextInt();
                    totalBill += 20 * quantity;
                    break;
                case 3:
                    System.out.print("Enter quantity of Dal: ");
                    quantity = sc.nextInt();
                    totalBill += 150 * quantity;
                    break;
                case 4:
                    System.out.print("Enter quantity of Rice: ");
                    quantity = sc.nextInt();
                    totalBill += 100 * quantity;
                    break;
                case 5:
                    System.out.print("Enter quantity of Cold Drink: ");
                    quantity = sc.nextInt();
                    totalBill += 50 * quantity;
                    break;
                case 0:
                    // Exit loop
                    break;
                default:
                    System.out.println("Invalid choice! Please select again.");
            }
        } while (choice != 0);

        // Final bill
        System.out.println("\n================================");
        System.out.println(customerName + ", your total bill = " + totalBill + " Rs");
        System.out.println("Thank you! Visit Again 😊");
        System.out.println("================================");

        sc.close();
    }
}
