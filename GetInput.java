import java.io.BufferedReader;
import java.io.InputStreamReader;

class GetInput{
public static void main(String[] args) throws Exception{

InputStreamReader isr=new InputStreamReader(System.in);
BufferedReader br=new BufferedReader(isr);

System.out.print("Enter something");
String input=br.readLine();

System.out.println("You Entred: "+input);
}
}