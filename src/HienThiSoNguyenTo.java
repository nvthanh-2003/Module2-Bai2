import java.util.InputMismatchException;
import java.util.Scanner;

public class HienThiSoNguyenTo {
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numbers = 20;

        try {
            System.out.print("Bạn muốn in ra bao nhiêu số nguyên tố đầu tiên? (Mặc định 20): ");
            if (scanner.hasNextLine()) {
                String input = scanner.nextLine().trim();
                if (!input.isEmpty()) {
                    numbers = Integer.parseInt(input);
                }
            } else {
                numbers = scanner.nextInt();
            }
        } catch (InputMismatchException | NumberFormatException e) {
            System.out.println("Lỗi nhập liệu. Sử dụng giá trị mặc định: 20");
        }

        if (numbers <= 0) {
            System.out.println("Số lượng số nguyên tố cần in phải lớn hơn 0.");
            return;
        }

        int count = 0;

        int N = 2;

        System.out.println("\n" + numbers + " số nguyên tố đầu tiên là:");
        while (count < numbers) {
            if (isPrime(N)) {
                System.out.print(N + " ");
                count++;
            }

            N++;
        }

        System.out.println();
        scanner.close();
    }
}
