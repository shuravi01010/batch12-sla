package Assignment_02;
//Here are examples of all four Java access modifiers—public, private, protected, and default (no modifier)—demonstrated in a single Java class:
public class Q3_All_AccessModifierExample {
    public int publicVar = 1;           // Accessible from anywhere
    private int privateVar = 2;         // Accessible only within this class
    protected int protectedVar = 3;     // Accessible within package and subclasses
    int defaultVar = 4;                  // Default access: accessible within package only

    public void publicMethod() {
        System.out.println("Public method");
    }

    private void privateMethod() {
        System.out.println("Private method");
    }

    protected void protectedMethod() {
        System.out.println("Protected method");
    }

    void defaultMethod() {
        System.out.println("Default method");
    }

    public void display() {
        System.out.println("publicVar = " + publicVar);
        System.out.println("privateVar = " + privateVar);
        System.out.println("protectedVar = " + protectedVar);
        System.out.println("defaultVar = " + defaultVar);
    }
}

