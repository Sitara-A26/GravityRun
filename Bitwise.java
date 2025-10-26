public class Bitwise {
    public static void main(String[] args){
        int a=5;
        int b=3;
        int c=20;
        System.out.println("a= "+a+",b= "+b+",c= "+c);
        
        //bitwise And
        System.out.println("a&b="+(a&b));

        //bitwise OR
        System.out.println("a|b="+(a|b));

        //Bitwise XoR
        System.out.println("a^b= "+(a^b));

        //Bitwise Not
        System.out.println("~a="+(~a));

        //Left shift
        System.out.println("a<<1= "+(a<<1));

        //Right Shift
        System.out.println("c>>2="+(c>>2));

        //Unsigned Right Shift
        int neg=-20;

        System.out.println("neg>>2= "+(neg>>2));
    }
    
}
