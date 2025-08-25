package Assignment_02;

public class Q3_Accessing_from_SamePackageAccess {
    public static void main(String[] args) {
        Q3_All_AccessModifierExample obj = new Q3_All_AccessModifierExample();

        // Cannot access privateVar -> Compile-time error
        // System.out.println(obj.privateVar); ❌

        System.out.println(obj.defaultVar);     // ✅
        System.out.println(obj.protectedVar);   // ✅
        System.out.println(obj.publicVar);      // ✅
    }
}
