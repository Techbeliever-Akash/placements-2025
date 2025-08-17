import java.util.Scanner;

public class Pattern2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int m = s.nextInt();

        //OuterLoop
        for(int i = 1; i <= n; i++){
            //InnerLoop
            for(int j = 1; j <= m; j++){
                //Cell --> (i,j)
                if(i == 1 || j == 1 || i == n || j == m) {
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println("");
        }
    }
}
