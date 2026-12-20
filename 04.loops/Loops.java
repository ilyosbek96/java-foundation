
public class Loops {
    public static void main(String[] args) {
        /**
         * LOOPs
         * - for loop
         * - while loop
         **/
        System.out.println("====== FOR LOOP ======");
        for (int i = 1; i <= 10; i++) {
            System.out.println("i: " + i);
        }

        System.out.println("====== WHILE LOOP ======");
        int x = 1;
        while (x <= 10) {
            System.out.println("x: " + x);
            x++;
        }

        int i = 10;
        do {
            System.out.println("Execetued");

        } while (i < 5);

        System.out.println("====== BREAK/CONTINUE ======");

        for (int y = 1; y <= 10; y++) {
            if (y == 5)
                continue; // skip(tashlab ketish)
            if (y == 8)
                break; // stop(toxtash)
            System.out.println("y: " + y);

        }

    }
}
