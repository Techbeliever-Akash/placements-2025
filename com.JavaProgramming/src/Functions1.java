import java.util.Scanner;

public class Functions1 {
    public static void printMyName(String name) {
        System.out.println(name);
        return;

    }

    public static void printMyAge(int Age) {
        System.out.println(Age);
        return;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        printMyName(name);

        int Age = sc.nextInt();
        printMyAge(Age);
    }
}
