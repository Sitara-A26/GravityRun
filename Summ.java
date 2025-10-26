 import java.util.*;
 
 public class Summ{
    public static void main(String args[]){
        System.out.println("Enter radius");
        Scanner sc=new Scanner(System.in);
         float radi=sc.nextFloat();
         float area= 3.142f*radi*radi;
         System.out.println(area);
    }
}