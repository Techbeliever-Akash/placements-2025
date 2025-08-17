import java.util.Scanner;

public class MenuDrivenProgram {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int input;

        do {
            int marks = s.nextInt();
            if(marks >= 90) {
                System.out.println("This is good");
            }
            else if(marks >= 60 && marks <= 89) {
                System.out.println("This is also good");
            }
            else if(marks >= 0 && marks <= 59) {
                System.out.println("This is good as well");
            }
            else {
                System.out.println("Invalid input");
            }
            System.out.println("Want to continue, 1 for yes and 0 for no");
            input = s.nextInt();
        } while(input == 1);

    }
}
