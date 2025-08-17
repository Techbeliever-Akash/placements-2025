import java.util.Scanner;

public class Practice5 {
    public static boolean IsElligible(int Age) {
        if(Age > 18){
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Age = sc.nextInt();

        System.out.println(IsElligible(Age));
    }
}
