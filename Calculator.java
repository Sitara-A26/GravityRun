package java;
import java.util.Scanner;

class Calculator{
 public static void main(String[] args){
Scanner sc= new Scanner(System.in);

System.out.print("Enter first number");
int a= sc.nextInt();

System.out.println("Enter second number");
int b= sc.nextInt();

System.out.println("SELECT OPERATIONS= +,-,*,%,/");

char op= sc.next().charAt(0);

int result 0;
 switch(op) {
    case '+' -> a + b;
    case '-' -> a - b;
    case '*' -> a * b;
    case '%' -> a % b;
    case '/' -> a / b;
    default -> {
        System.out.println("INVALID CHOICE");
        sc.close();
        return;
    }
};
sc.close();


System.out.println("Result:" + result);
}
}
