import java.io.BufferedReader;
import java.io.InputStreamReader;


   
   
   public class Buffered {
    public static void main(String[] args)throws Exception{
        InputStreamReader isr=new InputStreamReader(System.in);
        BufferedReader br=new BufferedReader(isr);

        System.out.println("Enter something:");
        String input=br.readLine();
        System.out.println("YOU ENTRED "+ input);
    }
    
}
