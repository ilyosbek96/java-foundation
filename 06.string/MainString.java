
public class MainString {
    public static void main(String[] args) {
        /** STRING */
        String text = "Uzbekistan - a countr with a great future";

        int length = text.length();

        System.out.println("length " + length); // (length) uzunligi
        System.out.println("uppercase " + text.toUpperCase()); // (toUpperCase) katta harf
        System.out.println("toLowerCase " + text.toLowerCase()); // (toLowerCase) kichkina harf
        System.out.println("trim " + text.trim()); // (trim) bosh joylarni olib tashlash(2-yonbosh)
        System.out.println("charAt " + text.charAt(13));// (charAt) indexsiga qarab xarfini olib beradi
        System.out.println("substring " + text.substring(5, 10)); // (substring) indexga qarab (5dan 10xarflagacha)

        String email = "test@gmail.com";
        System.out.println("contains: " + email.contains("@")); // (contains) argumentda bor oqligini tekshiradi

        System.out.println("replace: " + text.replace("Uzbekistan", "Ozarbayjan")); // (replace) ozgartirish kiritishda

        String firsName = "ilyosbek";
        String lastName = "Neo";
        System.out.println("contact: " + firsName.concat(lastName));// (concat)2ta stringdi br briga qoshish methodi

        String s1 = "Java";
        String s2 = "java";
        System.out.println("equals: " + s1.equals(s2)); // xammasini tekshiradi shunga qarab true yoki false qaytaradi
        System.out.println("equalsIgnoreCase: " + s1.equalsIgnoreCase(s2));// taqqoslaydi katta kichik harfni ahamiyati
                                                                           // yoq sozni tekshiradi

        String userName = "admin";
        String password = "admin123";

        if (userName.equals("admin") && password.equals("admin123")) {
            System.out.println("Successfully logger in!");
        } else {
            System.out.println("Incorrect username or password!");
        }

        String emptyText = "";
        System.out.println("empty: " + emptyText.isEmpty());// (isEmpty) bõsh stringligini tekshiradi

        String name = "Ilya";
        int age = 30;
        String formatText = String.format("My name is %s and My age is %d", name, age); // (+) ni orniga (format
                                                                                        // methodi)
        System.out.println(formatText);
    }
}
