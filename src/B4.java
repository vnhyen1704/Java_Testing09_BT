import java.util.Scanner;

public class B4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Nhập chuỗi: ");
        String input = scanner.nextLine();

        input = input.trim();

        if (input.isEmpty()) {
            System.out.println("Số từ trong chuỗi là: 0");
        } else {

            String[] words = input.split("\\s+");
            System.out.println("Số từ trong chuỗi là: " + words.length);
        }

        scanner.close();
    }
}