import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuffer sbf = new StringBuffer(scanner.nextLine());
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        String str = scanner.next();
        System.out.println(sbf.replace(a,b,str));



//        StringBuilder sb = new StringBuilder(scanner.nextLine());
//        String sb1 = sb.toString();
//        System.out.println(sb1.toUpperCase());


//        StringBuffer sbf = new StringBuffer(scanner.nextLine());
//        char c1 = scanner.next().charAt(0);
//        char c2 = scanner.next().charAt(0);
//        for (int i = 0; i < sbf.length(); i++){
//            if (sbf.charAt(i) == c1){
//                sbf.setCharAt(i, c2);
//            }
//        }
//        System.out.println(sbf);


//        StringBuilder sb = new StringBuilder(scanner.nextLine());
//        StringBuilder sb1 = new StringBuilder(scanner.nextLine());
//        int index = scanner.nextInt();
//        System.out.println(sb.insert(index, sb1));


//        Scanner scanner = new Scanner(System.in);
//        StringBuilder sb = new StringBuilder(scanner.nextLine());
//        System.out.println(sb.reverse());


//        StringBuilder sb = new StringBuilder();
//        sb.append("Hello, ");
//        sb.insert(3, "EF");
//        System.out.println(sb.charAt(3));
//        sb.setCharAt(3, 'n');
//        sb.deleteCharAt(2);
//        sb.replace(2, 5, "MN");
//        sb.reverse();
//        String s1 = sb.substring(4);

//        Scanner scanner = new Scanner(System.in);
//        try {
//            int n = scanner.nextInt();
//            int[] ns = new int[n];
//
//            for (int i = 0; i < ns.length; i++) {
//                ns[i] = scanner.nextInt();
//            }
//            int k = scanner.nextInt();
//            System.out.println(ns[k]);
//
//        } catch (InputMismatchException e) {
//            System.out.println("Error! You should enter a number instead of character!");
//            scanner.nextLine();
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("Error! You should enter a valid index! " +
//                    "Element of array cannot be founded!");
//        }


//        int a = 0;
//        int b = 0;
//        int sum = 0;
//        boolean success = false;
//        while (!success) {
//            try {
//                a = scanner.nextInt();
//                b = scanner.nextInt();
//                sum = a + b;
//                System.out.println("Sum of numbers: " + sum);
//                success = true;
//            } catch (InputMismatchException e) {
//                System.out.println("Error: Invalid data entered. Try again");
//                scanner.nextLine();
//            }
//        }


//        int n = scanner.nextInt();
//        int sum = 0;
//        int[] ns = new int[n];
//        for (int i = 0; i < ns.length; i++) {
//            try {
//                ns[i] = scanner.nextInt();
//                sum += ns[i];
//            } catch (InputMismatchException e) {
//                scanner.next();
//            }
//        }
//        System.out.println(sum);


//        Library library = new Library("Zhambyl", "Almaty");
//        Book book1 = null;
//        Book book2 = new Book(2, "Alice in Wonderland", "Lewis Carroll");
//        Book book3 = new Book(3, "The Murder of Roger Ackroyd", "Agatha Christie");
//        Book book4 = null;
//        Book book5 = new Book(5, "1984","George Orwell");
//        Book book6 = new Book(6, "As Time Goes By", "Michael Walsh");
//
//        System.out.println("Library name: " + library.getName() + " City: " + library.getCity());
//        library.addBook(book1);
//        library.addBook(book2);
//        library.addBook(book3);
//        library.addBook(book4);
//        library.addBook(book5);
//        library.addBook(book6);
//        library.printBooks();


//        Company company1 = new Company("Apple", null);
//        Company company2 = new Company("Samsung", new Worker("Kye", "Hyun Kyung"));
//        System.out.println(company1.getData());
//        System.out.println(company2.getData());


//        Scanner scanner = new Scanner(System.in);
//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        if (a == 4 || b == 4) {
//            throw new Validation("4 not allowed");
//        }


        //handler


//        try {
//            System.out.println(a / b);
//        } catch (ArithmeticException e) {
//            System.out.println("Division by zero");
//        } catch (Exception e) {
//            System.out.println("error");
//        }


        //соединение

//        FileReader reader = null;
//        try {
//            reader = new FileReader("data.txt");
//        } catch (FileNotFoundException e) {
//            System.out.println("smth with ur file");
//        } finally {
//            reader.close;
//        }


//       int n = scanner.nextInt();
//       int [] ns = new int[n];
//       for (int i = 0; i < ns.length; i++){
//           try {
//               ns[i] = scanner.nextInt();
//           } catch (InputMismatchException e) {
//               scanner.next();
//               ns[i] = 0;
//           }
//       }
//       for (int i = 0; i < ns.length; i++) {
//           System.out.println(Math.pow(ns[i], 2));
//       }
    }
}
