import java.util.Scanner;

public class NamesArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of names: ");
        int n = sc.nextInt();  // number of names
        sc.nextLine(); // consume newline left by nextInt()
        
        String[] names = new String[n];
        
        // Taking input
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }
        
        // Displaying names
        System.out.println("\nThe names you entered are:");
        for (int i = 0; i < n; i++) {
            System.out.println(names[i]);
        }
        
        sc.close();
    }
}
