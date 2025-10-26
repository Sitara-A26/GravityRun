class FunOvrLoad{
void add(int a,int b){
int sum;
sum=a+b;
System.out.println(sum);
}
void add(double a,double b){
double total;
total=a+b;
System.out.println(total);
}
}
class MainFunOvrLoad{
public static void main(String[] args){
FunOvrLoad obj =new FunOvrLoad();
obj.add(10,20);
obj.add(10.2,20.3);
}
}
