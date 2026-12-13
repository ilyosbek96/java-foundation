
public class Conditions {
    public static void main(String[] args) {
        // CONDITIONS (SHARTLASH DEGANI)
        // IF, ELSE IF, IF
        // ternary Operator (Shorthand if-else)
        // switch

        System.out.println("====== IF CONDITION ======");
        int temperature = 10;

        if (temperature > 30) {
            System.out.println("The weather is very hot!");
        } else if (temperature >= 20) {
            System.out.println("The weather is very warm!");
        } else {
            System.out.println("The weather is very cold!");
        }

        System.out.println("====== NESTED IF ======"); // ICHMA ICH OZISH
        int n = 5;
        if (n > 0) {
            System.out.println("condition-1 executed");
            if (n == 5) {
                System.out.println("condition-2 executed");
            }
        }
        int age = 30;
        boolean isStudent = false;

        if (age > 25 || isStudent) { // ( || or bittasi mos kelish kerak, && ikkitasi mos bolish kerak)
            System.out.println("get your discount!");
        }
        System.out.println("====== ternary Operator (Shorthand if-else) ======");
        int number = 10;
        // if (number % 2 == 0) {
        // System.out.println("even number");
        // } else {
        // System.out.println("odd number");
        // }

        String message = (number % 2 == 0) ? "even number" : "odd number"; // (?-if), (:-else)
        System.out.println(message);

        System.out.println("====== switch ======");
        char grade = 'A';

        switch (grade) {
            case 'A':
                System.out.println("Excellent");
                break;
            case 'B':
                System.out.println("Good");
                break;
            case 'F':
                System.out.println("Fail");
                break;
            default:
                System.out.println("Invalid grade!");

        }

    }
}
