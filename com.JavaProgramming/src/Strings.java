import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//
//        System.out.println("My name is : "+ name);
        //Concatenation
        String FirstName = "Tony";
        String SecondName = "Stark";
        String FullName = FirstName +" "+ SecondName;

        System.out.println(FullName.length());

        for(int i=0; i<FullName.length(); i++){
            System.out.println(FullName.charAt(i));
        }

    }
}
