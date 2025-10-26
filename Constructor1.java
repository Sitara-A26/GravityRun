public class Constructor1 {
    
    String sname;
    int srollno;

    Constructor1(){
        sname ="Afsheen";
        srollno =82;
    }
        
    void display(){
        System.out.println("Student name is " + sname + " Student Rollno is "+ srollno);
      }

      public static void main(String[] args){
        Constructor1 c=new Constructor1();
        c.display();

      }
}
