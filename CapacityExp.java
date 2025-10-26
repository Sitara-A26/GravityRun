public class CapacityExp {
    public static void main(String[] args){
        StringBuffer sb = new StringBuffer();
System.out.println(sb.capacity());  // Default: 16
sb.append("Hello World");
System.out.println(sb.capacity());  // Might still be 16 (depends on content length)

    }
}
