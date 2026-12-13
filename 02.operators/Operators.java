public class Operators {
    public static void main(String[] args) {
        /**
         * Arithmetic Operators: +, -, *, /, %, ++, --
         * Assignment Operators: +=, -=, *=, /=
         * Comparison Operators: >, <, >=, <=, ==, !=,
         * Logical Operators: &&, ||, !
         **/
        System.out.println("===== Arithmetic Operators =====");
        int a = 10;
        int b = 5;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        int c = 5;
        c++;
        System.out.println("c: " + c);

        c--;
        System.out.println("c:" + c);

        int d = 5;
        int e = d++; // post-increment(avval eski qiymat ishlatilinadi va 1-ga qoshiladi) agar
                     // ++d(pre-increment) yozilsa
                     // tesqarisi boladi

        System.out.println("d: " + d);
        System.out.println("e: " + e);

        System.out.println("===== Assignment Operators =====");
        // Assignment Operators: +=, -=, *=, /=
        int f = 15;
        f += 5;
        System.out.println("f += 5: " + f);

        f -= 5;
        System.out.println("f -= 5: " + f);

        f *= 5;
        System.out.println("f *= 5: " + f);

        f /= 5;
        System.out.println("f /= 5: " + f);

        System.out.println("===== Comparison Operators =====");
        // Comparison Operators: >, <, >=, <=, ==, !=,
        int g = 10;
        int x = 15;

        System.out.println("g < x: " + (g < x)); // kichikmi
        System.out.println("g > x: " + (g > x)); // kattami
        System.out.println("g >= x: " + (g >= x)); // katta yoki tengmi
        System.out.println("g <= x: " + (g <= x)); // kichik yoki tengmi
        System.out.println("g == x: " + (g == x)); // tengmi
        System.out.println("g != x: " + (g != x)); // teng emasmi

        System.out.println("===== Logical Operators =====");
        // Logical Operators: &&:, ||, !
        boolean condition1 = true;
        boolean condition2 = false;

        System.out.println("condition1 && condition2: " + (condition1 && condition2)); // va degani (xamma shartlar
                                                                                       // togri kelsa true aksxolda
                                                                                       // false)
        System.out.println("condition1 || condition2: " + (condition1 || condition2)); // 1tasi togri bolsa true yoki
                                                                                       // false qaytaradi)
        System.out.println("!condition1: " + (!condition1)); // true bolsa falsega , false bolsa truega ozgartirish
    }
}
