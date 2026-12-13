import java.util.*;

class TitleCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your feedback.");
        String s = sc.nextLine().toLowerCase() + " ";

        String word = "";
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != ' ') {
                word += ch;
            } else if (!word.isEmpty()) {
                String capitalized = Character.toUpperCase(word.charAt(0)) + word.substring(1);
                result += capitalized + " ";
                word = "";
            }
        }

        System.out.println(result.trim());
        sc.close();
    }
}
