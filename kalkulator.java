import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("napisz pierwsza liczbe");
        int liczba1 = scanner.nextInt();
        System.out.println("kolejna");
        int liczba2 = scanner.nextInt();
        System.out.println("teraz dzialanie");
        scanner.nextLine();
        String dzialanie = scanner.nextLine();

        if (dzialanie.equals("+")) {
            System.out.println("wynik:");
            System.out.println(liczba1 + liczba2);
        }
        if (dzialanie.equals("-")) {
            System.out.println("wynik:");
            System.out.println(liczba1 - liczba2);
        }
        if (dzialanie.equals("/")) {
            System.out.println("wynik:");
            System.out.println(liczba1 / liczba2);
        }
        if (dzialanie.equals("*")) {
            System.out.println("wynik:");
            System.out.println(liczba1 * liczba2);
        }
        if (dzialanie.equals("^")) {
            System.out.println("wynik:");
            System.out.println(liczba1 ^ liczba2);
        }
        scanner.close();
    }
}
