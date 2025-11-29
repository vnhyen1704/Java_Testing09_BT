import java.util.Scanner;

public class B1 {

    public static boolean isVowel(char c) {
        char lower = Character.toLowerCase(c);
        return (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u');
    }


    public static String removeVowels(String input) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (!isVowel(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập chuỗi: ");
        String input = scanner.nextLine();

        String output = removeVowels(input);
        System.out.println("Chuỗi sau khi xóa nguyên âm: " + output);

        scanner.close();
    }
}