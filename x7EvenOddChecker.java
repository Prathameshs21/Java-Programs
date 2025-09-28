import java.util.Scanner;

public class x7EvenOddChecker {

    // Method to check even or odd
    public static void isEven(int num) {
        if (num % 2 == 0)
            System.out.println(num + " is Even");
        else
            System.out.println(num + " is Odd");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        isEven(num);

        sc.close();
    }
}
