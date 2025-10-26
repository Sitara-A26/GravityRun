public class Conditional {
    public static void main(String[] args){
        int age=23;

        //conditional operator
        String result=(age>=18)?"Eligible to vote":"NOT ELIGIBLE TO VOTE";

        System.out.println("Age: "+age);
        System.out.println("Status: "+result);

        //otherone
       int a=10;
       int b=9;

       int max=(a>b)?a:b;
       System.out.println("Maximum value= "+max);
       



    }
    
}
