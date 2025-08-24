package Assignment_02;
import java.util.Arrays;

public class Q5_Data_Type_Primitive_NonPrimitive {
    // Primitive Data Types
    byte byteVar = 10;
    short shortVar = 200;
    int intVar = 5000;
    long longVar = 100000000L;
    float floatVar = 5.75f;
    double doubleVar = 19.99;
    char charVar = 'A';
    boolean booleanVar = true;

    // Non-Primitive (Reference) Data Types
    String stringVar = "Hello, Java!";
    int[] intArray = {1, 2, 3, 4, 5};
    Integer integerObj = 100; // Wrapper class
    StringBuilder sb = new StringBuilder("StringBuilder Example");

    // Method to display all variables
    public void showAllData() {
        // Primitive
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + booleanVar);

        // Non-Primitive
        System.out.println("String: " + stringVar);
        System.out.println("int[]: " + Arrays.toString(intArray));
        System.out.println("Integer (Wrapper): " + integerObj);
        System.out.println("StringBuilder: " + sb.toString());
    }

    // Main method
    public static void main(String[] args) {
        Q5_Data_Type_Primitive_NonPrimitive obj = new Q5_Data_Type_Primitive_NonPrimitive();
        obj.showAllData();
    }
}
