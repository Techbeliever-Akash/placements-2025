import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("No. of rows :");
        int n = s.nextInt();
        System.out.println("No. of stars :");
        int m = s.nextInt();

        //OuterLoop
        for(int i = 1; i<=n; i++){
            //InnerLoop
            for(int j = 1; j<= m; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
