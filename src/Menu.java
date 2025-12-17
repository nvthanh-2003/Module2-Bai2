import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        int choice = -1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Menu");
        System.out.println("1. Gà Quay");
        System.out.println("2. Tôm Chiên");
        System.out.println("3. Vịt Lộn");
        System.out.println("0. Exit");
        System.out.println("Vui lòng chọn menu: ");
        choice = sc.nextInt();

        switch (choice){
            case 1:
                System.out.println("Bạn đã chọn gà quay");
                break;
            case 2:
                System.out.println("Bạn đã chọn tôm chiên");
                break;
            case 3:
                System.out.println("Bạn đã chọn vịt lộn");
                break;
                case 0:
                    System.exit(0);
                    default:
                        System.out.println("Số bạn chọn không đúng");
        }
    }
}
