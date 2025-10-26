public class Car {
    String color;
    int speed;
    int price;

    void drive(){
        System.out.println("The car is driving at " + speed+ "km/hr" + "price  is "+price+"color is "+color);
    }

    public static void main(String[] args){
        Car mycar=new Car();
        mycar.color="Red";
        mycar.speed=100;
        mycar.price=10000;
        mycar.drive();

     }
      
    
}
