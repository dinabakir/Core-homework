package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ClassworkArrayList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();

        System.out.println(list.isEmpty());

        list.add("A");
        list.add("B");
        list.add("C");

        list2.add("D");
        list2.add("E");
        list2.add("C");

        list.addAll(list2);
        list.removeAll(list2);

        list.remove(0);
        list.remove("A");

        System.out.println(list.contains("hii"));
        System.out.println(list.isEmpty());

        Collections.sort(list2);
        Collections.sort(list, Comparator.reverseOrder());


//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(2);
//        list.add(25);
//        list.add(37);
//
//        System.out.println(list.indexOf(2));
//
//        list.clear();
//        list.get(2);
//
//        System.out.println(list.size());
    }
}
