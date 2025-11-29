import java.util.Scanner;

public class B7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Nhập chuỗi: ");
        String input = scanner.nextLine();

        boolean doiXung = true; // giả sử ban đầu là đối xứng


        for (int i = 0; i < input.length() / 2; i++) {
            if (input.charAt(i) != input.charAt(input.length() - 1 - i)) {
                doiXung = false;
                break;
            }
        }


        if (doiXung) {
            System.out.println("Chuỗi này là đối xứng.");
        } else {
            System.out.println("Chuỗi này không đối xứng.");
        }

        scanner.close();
    }
}