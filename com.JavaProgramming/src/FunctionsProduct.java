import java.util.Scanner;

public class FunctionsProduct {
//    public static int calculateProduct(int a, int b) {
//        int product = a * b;
//        return product;
//
//    }

    public static int calculateProduct(int a, int b) {
        return a * b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("The product of 2 numbers is: " + calculateProduct(a, b));
    }
}