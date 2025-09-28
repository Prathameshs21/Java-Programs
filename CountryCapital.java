import java.util.Scanner;

public class CountryCapital {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking country name as input
        System.out.print("Enter country name: ");
        String country = sc.nextLine();

        // Switch case to print capital
        switch (country.toLowerCase()) {
            case "india":
                System.out.println("Capital: New Delhi");
                break;
            case "usa":
                System.out.println("Capital: Washington, D.C.");
                break;
            case "japan":
                System.out.println("Capital: Tokyo");
                break;
            case "france":
                System.out.println("Capital: Paris");
                break;
            case "germany":
                System.out.println("Capital: Berlin");
                break;
            default:
                System.out.println("Capital not found for " + country);
        }

        sc.close();
    }
}
