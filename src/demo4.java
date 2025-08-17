import java.util.Scanner;

public class demo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String");
        String input = sc.nextLine();
        if (!input.matches("[a-zA-Z]+")) {
            System.out.println("Invalid input");
            return;
        }
        String[] words = input.toLowerCase().split(" ");
        boolean[] counted = new boolean[words.length];

        for(int i = 0; i < words.length; i++) {
            if (counted[i]) continue;

            int count = 1;
            for (int j = 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                    counted[j] = true;
                }
            }
            String word = words[i];
            String capitalized = word.substring(0, 1).toUpperCase() + word.substring(1);
            System.out.println(capitalized + " " + count);
        }
    }
}
