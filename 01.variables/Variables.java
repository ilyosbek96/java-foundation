
public class Variables {
    public static void main(String[] args) {
        System.out.println("Hello Variables");
        // What is Variable? malumot manzili

        // int age = 25;
        // System.out.println(age);

        // String name = "ilyosbek";
        // System.out.println(name);

        // BIT 0 | 1
        // A => 01000001
        // BYTE => 1 BYTE (01000001)

        System.out.println("====== data types =====");

        System.out.println("====== Primitive  data type =====");
        System.out.println("====== Integer =====");

        byte temprature = 21;
        System.out.println("temprature:" + temprature);

        int age = 25;
        System.out.println("age:" + age);

        // LONG katta sonlar uchun
        long population = 8000000000L;
        System.out.println("population:" + population);

        System.out.println("====== Floating-Point =====");
        // double => oxrigi qoldiq soni anq bolsa ishlatiladi
        double price = 20.999999;
        System.out.println("price:" + price);

        // float => oxrigi qoldiq soni anq bolmasa ishlatiladi
        float price_float = 21.9f;
        System.out.println("price_float:" + price_float);

        System.out.println("====== Character =====");
        // char => bitta narsani ushlashda yordam beradi misol A baxosi
        // chardan foydalanayotganda bittlik qoshtirnoq qoyiladi
        char grade = 'A';
        System.out.println("grade:" + grade);

        System.out.println("====== Boolean =====");

        boolean isAdmin = false;
        System.out.println("isAdmin " + isAdmin);

        System.out.println("====== Non-primitive Data Types =====");
        /*
         * "String", "Array", "List", "Set", "Stack", "Vector", "Dictionary",
         * "All user-defined classes", "etc".,
         */

        String name = "Ilyosbek";
        System.out.println("name: " + name);
    }
}
