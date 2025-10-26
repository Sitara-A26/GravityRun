public class Intern {
    public static void main(String[] args){
        
        String s1 = new String("Hello");
String s2 = s1.intern();
System.out.println(s1 == s2); 
System.out.println("Hello" == s2); 

    }
}
