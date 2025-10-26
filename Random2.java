public class Random2 {
    public static void main(String[] args){
        int [] name=new int[10];

        for(int i=0 ; i<name.length; i++){
            name[i]=(int)(Math.random()*100);
          }

          for(int i=0;i<name.length;i++){


          System.out.print(name[i]+" ");
          }
    }
}
