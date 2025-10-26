
public class DoWhileExample {
    public static void main(String[] args) {
        int i = 1;  // starting number

        do {
            if (i % 3 == 0) {   // check if odd
                System.out.println(i);
            }
            i++;
        } while (i <= 20);  // prints odd numbers from 1 to 20
    }
}
