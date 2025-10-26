import java.util.Scanner;

public class Grade{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter your marks");
          int marks=sc.nextInt();

        switch(true){

             case(marks>=95):
                    System.out.println("1st Rank");
                break;
            
            case(marks>=70):
                    System.out.println("2nd Rank");
                    break;
            
            case(marks>=60):
                System.out.println("3rd Rank");
                    break;
            
            default :
                System.out.println("Good");
            } 
            sc.close();  
          }

     }




















