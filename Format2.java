// public class Format2 {
    import java.util.Locale;

public class Format2 {
    public static void main(String[] args) {
        double price = 25500.50;
        
        // Simple formatting
        String simple = String.format(Locale.ENGLISH, "₹%.2f", price);
        System.out.println("Simple: " + simple); // Simple: ₹25500.50
        
        // With thousand separators
        String withCommas = String.format(Locale.ENGLISH, "₹%,.2f", price);
        System.out.println("With commas: " + withCommas); // With commas: ₹25,500.50
        
        // For larger amounts (lakhs)
        double lakhAmount = 150000.75;
        String lakhFormat = String.format(Locale.ENGLISH, "₹%,.2f", lakhAmount);
        System.out.println("Lakh amount: " + lakhFormat); // Lakh amount: ₹1,50,000.75
    }
}

