// import java.util.Scanner;

// public class PrimeNum {
//     public static void main(String[] args){
//         Scanner input=new Scanner(System.in);

//         System.out.println("enter a number");
//         int n=input.nextInt();



//         int div=2;
//         boolean isPrime=true;

//         while(div<n){

//             if(n%2==0){
//                 isPrime=false;
//                 break;

//             }
//             div=div+1;
//         }
      
//           if(isPrime && n>1){
//             System.out.println("Prime");
//           }else{
//             System.out.println("Not Prime");
//           }
//            input.close();
//     }
  






// import java.util.Scanner;

// public class PrimeNum {
//     public static void main(String[] args){
//         Scanner input = new Scanner(System.in);

//         System.out.println("Enter a number:");
//         int n = input.nextInt();

//         boolean isPrime = true;

//         if (n <= 1) {
//             isPrime = false;
//         } else {
//             int div = 2;
//             while (div <= n / 2) {   // check divisors up to n/2
//                 if (n % div == 0) {  // check divisibility with current div
//                     isPrime = false;
//                     break;
//                 }
//                 div++;
//             }
//         }

//         if (isPrime) {
//             System.out.println("Prime");
//         } else {
//             System.out.println("Not Prime");
//         }

//         input.close();
//     }
// }


 import java.util.Scanner;

public class PrimeNum{
    public static void main(String[] args){
    Scanner input=new Scanner(System.in);

    System.out.print("Enter a number");
    int n=input.nextInt();


    //Prime numbers are always greater than 1
    if(n<=1){
        System.out.println("Not prime");
    }else{
        boolean isPrime=true;  //assume its Prime
    }
      
    for(int i=2;i<n;i++){
        if(n%i==0){
            isPrime=false;
            break;
        }
    }

    if(isPrime){
        System.out.println("Prime");

    }else{
        System.out.println("Not Prime");
    }
      input.close();
    }
}