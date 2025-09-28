import java.util.Scanner;

public class x8LargestOfThree {

    // Method to find largest
    public static int largest(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int n2 = sc.nextInt();
        System.out.print("Enter third number: ");
        int n3 = sc.nextInt();

        System.out.println("Largest number = " + largest(n1, n2, n3));

        sc.close();
    }
}
