import java.util.Scanner;

public class x1.AreaPerimeter {



    public static void perimeter(double length, double breadth){
        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter = " + perimeter);

    }


        public static void area(double length, double breadth){
        double area = length * breadth;
        System.out.println("Area = " + area);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double breadth = sc.nextDouble();

        perimeter(length, breadth);
        area(length, breadth);


        sc.close();
    

    }
}