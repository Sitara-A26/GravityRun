import java.util.Scanner;

public class Prime {
    public static void main(String[] args){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        
        int n=sc.nextInt();
        int i=1;
        int c=0;

       for(i=1;i<=n;i++){
        if(n%i==0){
            c++;
        }
    }
         if(c==2){
            System.out.println(n+ "  IS A PRIME NUMBER");
         } else {
            System.out.println( n +  "  IS NOT A PRIME NUMBER");
         }

          sc.close();
       }

       }
       





