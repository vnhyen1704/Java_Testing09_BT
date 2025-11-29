import java.util.Scanner;

public class B11 {
    // Hàm kiểm tra chuỗi con có chứa tất cả ký tự của t không
    public static boolean containsAll(String sub, String t) {
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (sub.indexOf(c) == -1) {
                return false;
            }
        }
        return true;
    }

    public static String minWindow(String s, String t) {
        String result = "";
        int minLen = Integer.MAX_VALUE;

        // Duyệt tất cả chuỗi con của s
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j);

                // Kiểm tra chuỗi con có chứa tất cả ký tự của t không
                if (containsAll(sub, t)) {
                    if (sub.length() < minLen) {
                        minLen = sub.length();
                        result = sub;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập chuỗi s
        System.out.print("Nhập chuỗi s: ");
        String s = scanner.nextLine();

        // Nhập chuỗi t
        System.out.print("Nhập chuỗi t: ");
        String t = scanner.nextLine();

        // Tìm kết quả
        String result = minWindow(s, t);

        System.out.println("Chuỗi con nhỏ nhất chứa tất cả ký tự của t là: " + result);

        scanner.close();
    }
}