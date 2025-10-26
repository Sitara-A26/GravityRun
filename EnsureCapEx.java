public class EnsureCapEx {
    public static void main(String[] args){
        StringBuffer sb = new StringBuffer();
System.out.println(sb.capacity());  // 16
sb.ensureCapacity(50);
System.out.println(sb.capacity());  // >= 50

    }
}
