package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class Practice1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        HashSet<Integer> set1 = new HashSet<>();
//        while (true) {
//            int n = scanner.nextInt();
//            if (n == 0) break;
//            set1.add(n);
//        } int m = scanner.nextInt();
//        if (set1.contains(m)) System.out.println("Number " + m +" included in the set.");
//        else System.out.println("Number " + m + " not included in the set.");


        HashSet<String> set1 = new HashSet<>();
        HashSet<String> set2 = new HashSet<>();
        while (true) {
            String string1 = scanner.next();
            if (string1.equals("exit")) {
                break;
            }
            set1.add(string1);
        }
        while (true) {
            String string2 = scanner.next();
            if (string2.equals("exit")) {
                break;
            }
            set2.add(string2);
        }
        set1.addAll(set2);

        System.out.println(set1);


//        HashSet<Integer> set1 = new HashSet<>();
//        while (true) {
//            int n = scanner.nextInt();
//            if (n == 0) break;
//            set1.add(n);
//        }
//        System.out.println(set1);


//        HashSet<String> set1 = new HashSet<>();
//        int n = 0;
//        while (true) {
//            String str1 = scanner.next();
//            if (str1.equals("stop")) break;
//            str1  = str1.toLowerCase();
//            set1.add(str1);
//        }
//        int count = 0;
//        for (String word: set1) {
//            for (int i = 0; i < word.length(); i++) {
//                char ch = word.charAt(i);
//                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//                    count++;
//                }
//            }
//        }
//        System.out.println(count);


//        HashSet<Integer> set1 = new HashSet<>();
//        int i = 0;
//        while (true){
//            int n = scanner.nextInt();
//            if (n == 0) break;
//            set1.add(n);
//        } boolean has77 = false;
//        for (int el: set1) {
//            if (el == 77) {
//                has77 = true;
//            } }
//            if (has77) System.out.println("YES");
//            else System.out.println("NO");


//        ArrayList<Integer> list1 = new ArrayList<>();
//        ArrayList<Integer> list2 = new ArrayList<>();
//        int n = scanner.nextInt();
//        int i = 0;
//        while (i < n){
//            list1.add(scanner.nextInt());
//            i++;
//        }
//        int m = scanner.nextInt();
//        int j = 0;
//        while (j < m) {
//            list2.add(scanner.nextInt());
//            j++;
//        }
//        Collections.sort(list1);
//        System.out.println("\nSorted first array:");
//        for (int el: list1) System.out.print(el +" ");
//        Collections.sort(list2);
//        System.out.println("\nSorted second array:");
//        for (int el: list2) System.out.print(el +" ");
//        list1.addAll(list2);
//        Collections.sort(list1);
//        System.out.println("\nSorted third array:");
//        for (int el: list1) System.out.print(el +" ");
//        Collections.sort(list2);

//        while (true) {
//            int n = scanner.nextInt();
//            if (n == 0) break;
//            list.add(n);
//        }
//        for (int n : list) {
//            boolean isPrime = n > 1;
//            for (int i = 2; i * i <= n; i++) {
//                if (n % i == 0) {
//                    isPrime = false;
//                    break;
//                }
//            }
//            if (isPrime) {
//                System.out.print(n + " ");
//            }
//        }


//        ArrayList<Integer> list = new ArrayList<>();
//        int max = Integer.MIN_VALUE;
//        while (true) {
//            int n = scanner.nextInt();
//            if (n == 0) break;
//            if (n < 0) {
//                list.add(n);
//                if (max < n) {
//                    max = n;
//                }
//            }
//        }
//        System.out.println(list);
//        System.out.println(max);


//        ArrayList<Integer> duplicates = new ArrayList<>();
//        for (int i = 0; i < list.size(); i++) {
//            int current = list.get(i);
//            if (list.indexOf(current) != list.lastIndexOf(current) &&
//            !duplicates.contains(current)){
//                System.out.print(current + " ");
//                duplicates.add(current);
//            }
//        }


//        int n = scanner.nextInt();
//        int l = scanner.nextInt();
//        int r = scanner.nextInt();
//
//        ArrayList<Integer> list = new ArrayList<>();
//        int i = 0;
//        while (i < n) {
//            list.add(scanner.nextInt());
//            i++;
//        }
//        for (int j = r; j >= l; j--){
//            System.out.print(list.get(j) + " ");
//        }


//        for (int j = 0; j <= l; j++){
//            list.remove(j);
//        }
//        System.out.println(list);

//        ArrayList<Integer> listNew = new ArrayList<>();
//        for (int j = l; j <= r; j++) {
//            listNew.add(list.get(j));
//        }
//        Collections.sort(listNew, Comparator.reverseOrder());
//        System.out.println(listNew);


//        int sum = 0;
//        for (int j = l; j <= r; j++) {
//            sum += list.get(j);
//        }
//        System.out.println(sum);

//        for (int el: list){
//            if (list.indexOf(el) >= l && list.indexOf(el) <= r){
//                sum += el;
//            }
//        }
//        System.out.println(sum);


//        int k = 0;
//        for (int el : list) {
//            if (el > 0)
//                k++;
//        }
//        System.out.println(k);


//        Collections.sort(list);
//        System.out.println(list.get(n-2));


//        int n = scanner.nextInt();
//        ArrayList<Integer> list = new ArrayList<>();
//        int i = 0;
//        while (i < n){
//            list.add(scanner.nextInt());
//            i++;
//        }
//        int sum = 0;
//        for (int el: list){
//            sum += el;
//        }
//        System.out.println((double)sum/n);


//        int n = scanner.nextInt();
//        ArrayList<Integer> list = new ArrayList<>(n);
//        int  i = 0;
//        while (i < n) {
//            list.add(scanner.nextInt());
//            i++;
//        }
//        for (int el: list) {
//            el = el/2;
//            System.out.print(el + " ");
//        }
    }
}
