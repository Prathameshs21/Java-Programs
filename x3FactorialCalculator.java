import java.util.Scanner;

public class x3FactorialCalculator {

    public static long factorial(int n) {
        int factorial = 1;
        for(int i=1; i<=n; i++) {

            factorial = factorial * i;

        }
               
            return factorial;
        }

        public static void main (String[] args) {

            Scanner Sc = new Scanner (System.in);
            System.out.println("enter a number:");
            int num=Sc.nextInt();

            long result = factorial(num);
            
            System.out.println("factorial of " + num + " is: " + factorial(num));
            Sc.close();
        }
    }
