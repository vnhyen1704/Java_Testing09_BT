import java.util.Scanner;

public class B9 {
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập số phần tử
        System.out.print("Nhập số phần tử của mảng: ");
        int n = scanner.nextInt();
        int[] numbers = new int[n];

        // Nhập các phần tử (đã sắp xếp tăng dần)
        System.out.println("Nhập các phần tử (tăng dần):");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        // Nhập target
        System.out.print("Nhập target: ");
        int target = scanner.nextInt();

        // Gọi hàm
        int[] result = twoSum(numbers, target);

        System.out.println("Kết quả: [" + result[0] + ", " + result[1] + "]");

        scanner.close();
    }
}