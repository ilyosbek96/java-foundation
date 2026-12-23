import java.util.Arrays;

public class MainArray {
    public static void main(String[] args) {
        /**
         * array(birxil turdagi birnechta malumotlarni tartiblik saqlash uchun
         * ishlatilinadi)
         * Arrays: Object
         * state: length
         * methods:
         * toString(), sort(), binarySeasrch(),
         * copyOf(), copyOfRange(), equals()
         * Iteration methods: forEach, filter, map, reduce
         */

        int[] scores = { 85, 75, 95, 65, 55, 90 };
        char[] letters = { 'e', 'd', 'b', 'a' };

        System.out.println("scoress: " + Arrays.toString(scores)); // (Arrays class) toString
        System.out.println("length: " + scores.length);

        System.out.println("before: " + scores[3]);
        scores[4] = 45;
        System.out.println("after: " + scores[4]);

        System.out.println("======= sort() =======");
        Arrays.sort(scores);
        System.out.println("sort: " + Arrays.toString(scores));
        Arrays.sort(letters);
        System.out.println("letters: " + Arrays.toString(letters));

        System.out.println("======= binarySearch() =======");
        // binarySearch(albatta sort qilingan bolishi kerak)
        int index = Arrays.binarySearch(scores, 65);
        System.out.println("binarySearch:" + index);

        System.out.println("======= copyOf() =======");
        // copyOf() copy qilada va malumor qoshish imkoninixam beradi
        int[] newScores = Arrays.copyOf(scores, 10);
        System.out.println("newScores: " + Arrays.toString(newScores));

        System.out.println("======= copyOfRange() =======");
        // copyOfRange() indexdan indexgacha olib beradi
        int[] midScores = Arrays.copyOfRange(scores, 1, 3);
        System.out.println("midScores: " + Arrays.toString(midScores));

        System.out.println("======= equals() =======");
        // equals() taqqoslashda foydalanadi
        boolean isSame = Arrays.equals(scores, newScores);
        System.out.println("isSame: " + isSame);

        System.out.println("========== Iteration ==========");
        // Iteration methods: forEach, filter, map, reduce
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }
        System.out.println("==============================");
        for (int value : scores) {
            System.out.println(value);
        }

        System.out.println("====== ForEach =======");
        // javada ForEach dan methodidan fodalanishdan oldin stream methoddan
        // foydalanish kerak

        Arrays.stream(scores).forEach((score) -> {
            System.out.println("score: " + score);
        });

        System.out.println("======= filter ======"); // saralash
        int[] topScores = Arrays.stream(scores).filter(score -> {
            System.out.println("scores: " + score);
            return score >= 90;
        }).toArray(); // filter methodi togrodan togri array qaytara olmaydi shunig uchun toArray
                      // qoyiladi
        System.out.println("topScores: " + Arrays.toString(topScores));

        System.out.println("======= map ======"); // qoshimcha amallarni qilish
        int[] bonusScores = Arrays.stream(scores).map(score -> {
            System.out.println("score: " + score);
            return score + 5;
        }).toArray();
        System.out.println("bonusScores: " + Arrays.toString(bonusScores));

        System.out.println("======= reduce ======"); // raqamlar bilan ishlatiladi kopincha (yigindisini aniqlab beradi)
        int[] nums = { 1, 2, 3 };
        int totalSum = Arrays.stream(nums).reduce(0, (a, b) -> a + b);
        System.out.println("totalSum: " + totalSum);

    }
}
