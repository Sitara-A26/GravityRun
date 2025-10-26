import java.util.Scanner;

public class CirOfCircle {
    public static void main(String[] args){
        double circumference,radius,area;
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter Radius:");
        radius=sc.nextDouble();

        circumference=2*Math.PI*radius*radius;
        area=Math.PI*radius*radius;

        System.out.println("Area of circle is= "+area);
        System.out.println("The Circumference of circle is= "+circumference);
     
        sc.close();


    }
}
