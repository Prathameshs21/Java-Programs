import java.util.Scanner;

public class areaoftriangle {


     public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("enter base of triangle:");
        double b = sc.nextDouble();

        System.out.println("enter height of triangle:");
        double h = sc.nextDouble();

         double area = printArea(b, h);

        System.out.println("Area of triangle is: " + area);

        sc.close();
       
        
    }
       

        public static double printArea(double b, double h){ 
        return 0.5 * b * h;

        

        }
    
        
    }
    

