public class PrimitiveDataTypesMemory {
    public static void main(String[] args) {
        System.out.println("Memory size of Java Primitive Data Types (in bytes):");
        
        System.out.println("byte    : " + Byte.BYTES    + " bytes");
        System.out.println("short   : " + Short.BYTES   + " bytes");
        System.out.println("int     : " + Integer.BYTES + " bytes");
        System.out.println("long    : " + Long.BYTES    + " bytes");
        System.out.println("float   : " + Float.BYTES   + " bytes");
        System.out.println("double  : " + Double.BYTES  + " bytes");
        System.out.println("char    : " + Character.BYTES + " bytes");
        System.out.println("boolean : " + "JVM dependent (typically 1 bit, not precisely defined)");
    }
}
