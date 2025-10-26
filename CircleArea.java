import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input radius
        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextDouble();

        // Calculate area (π * r²)
        double area = Math.PI * radius * radius;

        // Display result
        System.out.println("The area of the circle is: " + area);

        sc.close();
    }
}
