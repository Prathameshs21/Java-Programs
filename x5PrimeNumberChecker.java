import java.util.Scanner;

public class x5PrimeNumberChecker {

    // Method to check prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false;  // 0 and 1 are not prime

        for (int i = 2; i <= Math.sqrt(n); i++) {  // check divisibility
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isPrime(num))
            System.out.println(num + " is a Prime Number");
        else
            System.out.println(num + " is NOT a Prime Number");

        sc.close();
    }
}
