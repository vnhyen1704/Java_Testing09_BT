import java.util.Scanner;

public class B5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Nhập chuỗi: ");
        String input = scanner.nextLine();


        input = input.trim();

        if (input.isEmpty()) {
            System.out.println("Kết quả: (chuỗi rỗng)");
        } else {

            String[] words = input.split("\\s+");


            String result = "";
            for (String word : words) {
                result = result + word.charAt(0) + " ";
            }

            result = result.trim();

            System.out.println("Kết quả: " + result);
        }

        scanner.close();
    }
}