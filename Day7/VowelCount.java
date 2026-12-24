import java.util.Scanner;
public class VowelCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int vowel = 0;
        int consonant = 0;
        System.out.println("Enter a String:");
        String str = sc.nextLine();
        String s = str.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a' || s.charAt(i) == 'e' ||s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
                vowel++;
            } else {
                consonant++;
            }
        }
        System.out.println("Vowel Count: " + vowel);
        System.out.println("Consonant Count: " + consonant);
    }
}