import java.util.Scanner;

public class Practice4 {
    public static double PrintCircumference(double radius) {
        return 2 * 3.14 * radius;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();

        System.out.println(PrintCircumference(radius));
    }
}
