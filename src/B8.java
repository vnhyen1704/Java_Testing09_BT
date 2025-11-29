import java.util.Scanner;

public class B8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Nhập chuỗi: ");
        String input = scanner.nextLine();

        String result = "";


        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);


            if (result.indexOf(c) == -1) {
                result = result + c;
            }
        }


        System.out.println("Chuỗi sau khi xóa ký tự lặp: " + result);

        scanner.close();
    }
}