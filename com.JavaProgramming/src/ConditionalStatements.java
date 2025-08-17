import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int age = s.nextInt();

        if(age > 18) {
            System.out.println("Adult");
        }

        else {
            System.out.println("Not Adult");
        }
    }
}
