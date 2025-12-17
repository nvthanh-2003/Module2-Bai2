import java.util.Scanner;

public class TinhTienLaiChoVay {
    public static void main(String[] args) {
        double money = 1.0;
        int month = 1;
        double interest = 1.0;
        System.out.print("Nhập số tiền vay: ");
        Scanner sc = new Scanner(System.in);
        money = sc.nextDouble();
        System.out.print("Nhập số tháng vay: ");
        month = sc.nextInt();
        System.out.print("Nhập lãi suất cho vay: ");
        interest = sc.nextDouble();
        double total = 0;
        for (int i = 1; i < month; i++) {
            total += money * (interest / 100) / 12 * month;
        }
        System.out.println("Tổng số tiền lãi: " + total);
    }
}
