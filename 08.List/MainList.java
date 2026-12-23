import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MainList {
    public static void main(String[] args) {
        /**
         * // List(attaydan farqi malumot qoshsa boladi)
         * LIST: ArrayList & LinkedList
         * State & method statelarni togridan togri ishlatsa bolmaydi method orqalik
         * ishlatiladi
         * add(), get(), set(), remove(), size(), clear()
         * addAll(), contains(), isEmpty(), indexOf()
         * Collections.sort()
         * iteration methods: forEach, filter, map, reduce
         */
        // LIST(interface(soya) va stringlardan tashkil topadi)
        List<String> names = new ArrayList<String>();
        // LIST(interface(soya) va Integer tashkil topadi)
        List<Integer> numbers = new ArrayList<Integer>();

        numbers.add(1);

        // add() => malumot qoshish methodi
        names.add("Alice");
        names.add("Neo");
        names.add("Leo");
        names.add("Shown");
        names.add("Justin");
        names.add(0, "Ilyosbek");
        System.out.println("names: " + names);

        // get() => malumot olish methodi
        String element = names.get(0);
        System.out.println("element: " + element);

        // set()=> malmotni ozgartirish
        names.set(1, "Jack");
        System.out.println("set: " + names);

        // remove() malumotni ochirish
        names.remove(4);
        System.out.println("remove: " + names);

        // siza()
        int size = names.size();
        System.out.println("size: " + size);

        // addAll() bir nechta malumot qoshish
        List<String> moreNames = new ArrayList<String>();
        moreNames.add("Messi");
        moreNames.add("Xavi");
        moreNames.add("Inesta");

        names.addAll(moreNames);
        System.out.println("moreNames: " + moreNames);
        System.out.println("names: " + names);

        // contains() malumot bor yoqligini tekshiradi
        boolean contains = names.contains("Ilyosbek");
        System.out.println("contains: " + contains);

        // isEmpty() list bosh bolsa true bosh bolmasa false qayataradi
        boolean isEmpty = names.isEmpty();
        System.out.println("isEmpty: " + isEmpty);

        System.out.println("======== iteration methods ========");
        // forEach, filter, map, reduce
        for (int i = 0; i < names.size(); i++) {
            System.out.println("value; " + names.get(i));
        }
        System.out.println("============================");
        for (String value : names) {
            System.out.println("value: " + value);
        }

        System.out.println("======= forEach =======");
        names.forEach(value -> System.out.println("value: " + value));

        System.out.println("======= filter =======");
        // filter togridan togri ishlamaydi uni COLLECT orqalik arrayga otkazvolish
        // kerak va stream() qilish kerak
        List<String> filteredNames = names.stream().filter(value -> {
            return value.startsWith("I");
        }).collect(Collectors.toList());
        IO.print("filteredNames: " + filteredNames);

        System.out.println("======= map =======");
        List<String> upperCaseNames = names.stream().map(value -> {
            return value.toUpperCase();
        }).collect(Collectors.toList());
        IO.print("upperCaseNames: " + upperCaseNames);

    }
}
