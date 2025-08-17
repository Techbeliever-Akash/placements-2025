public class StringsBuild {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);

        //char at index 0
        System.out.println(sb.charAt(0));

        //set char at index 0
        sb.setCharAt(0, 'P');
        System.out.println(sb);

        //insert a char at any index
        sb.insert(0, 'S');
        System.out.println(sb);

        //delete a letter
        sb.delete(0, 1);
        System.out.println(sb);

        //append at the end
        sb.append(" ");
        sb.append("u");
        System.out.println(sb);

        System.out.println(sb.length());
    }
}
