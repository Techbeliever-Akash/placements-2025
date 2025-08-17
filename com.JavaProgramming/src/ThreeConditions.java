import java.util.Scanner;

public class ThreeConditions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if(a == b){
            System.out.println("Equal");
        }

        else if (a > b) {
            System.out.println("a is greater");
        }

        else if (a < b) {
            System.out.println("a is smaller");
        }

        else {
            System.out.println("Invalid input");
        }
    }
}
