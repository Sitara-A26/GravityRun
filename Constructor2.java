public class Constructor2 {
    
    String  sname;
    int srollno;

    Constructor2(String n,int r){
        sname=n;
        srollno=r;
    }

    void display(){
        System.out.println("Student name is= " + sname+ " Roll number is= "+srollno);
    }

    public static void main(String[] args){
        Constructor2 c2=new Constructor2("Afsheen",82);
        c2.display();
    }
}
