class AddSub {
    int x=2;
    int y=5;

   public void add(){
        int sum;
        sum=x+y;
        System.out.println("Sum="+sum);

    }
     
  public  void sub(){
        int minus;
        minus=x-y;
        System.out.println( "Subtraction="+minus);
    }
 }
     class MulDiv extends AddSub {
         public void mul(){
            int product;
            product=x*y;
            System.out.println( "Multiplication="+product);

        }
         public void div(){
            float rem;
            rem=x/y;
            System.out.println( "Division="+rem);
        }
       
    }

    class Operators{
        public static void main(String[] args){
            MulDiv obj = new MulDiv();
            obj.add();
            obj.sub();
            obj.mul();
            obj.div();

        }
    }

