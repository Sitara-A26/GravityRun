public class Split {
    public static void main(String[] args){
  
//  String s = "apple,banana,grape";
// String[] fruits = s.split(",");
// for(String f : fruits) System.out.println(f);

            String s="a,b,c,d";
            String[] parts=s.split(",",3);
            for(String p:parts) System.out.println(p);

    }
}