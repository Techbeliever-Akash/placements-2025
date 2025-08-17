public class Strings2 {
    public static void main(String[] args) {
//        String name1 = "Tony";
//        String name2 = "Tony";
//
//        if(name1.compareTo(name2) == 0){
//            System.out.println("The strings are equal");
//        } else {
//            System.out.println("The strings are not equal");
//        }
        String Sentence = "My name is Tony Stark";
        String name = Sentence.substring(11,Sentence.length());
        String name1 = Sentence.substring(11);
        System.out.println(name);
        System.out.println(name1);
    }
}
