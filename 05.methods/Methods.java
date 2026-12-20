
public class Methods {
    public static void main(String[] args) {
        // METHODS (MALUBIR JOYDA MALUMBIR VAZIFANI BAJARUVCHI CODE BLOG)
        // DEFINE & CALL
        // PARAMETR & ARGUMENT
        // VOID & RETURN

        // call - argumet
        sayHello("ilyos");

        int returnValue = calculate(5, 10);
        System.out.println("returnValue: " + returnValue);
    }

    // define - parametr
    public static void sayHello(String name) {
        System.out.println("hello " + name);
    }

    public static int calculate(int a, int b) {
        return a + b;
    }

}
