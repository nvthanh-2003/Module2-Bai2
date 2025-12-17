import java.util.InputMismatchException;
import java.util.Scanner;

public class CacLoaiHinh {
    private static final char SYMBOL = '*'; // Ký hiệu chung dùng để vẽ

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            displayMenu();

            try {
                choice = scanner.nextInt();
                System.out.println("----------------------------------------------");

                switch (choice) {
                    case 1:
                        handlePrintRectangle(scanner);
                        break;
                    case 2:
                        handlePrintSquareTriangle(scanner);
                        break;
                    case 3:
                        handlePrintIsoscelesTriangle(scanner);
                        break;
                    case 0:
                        System.out.println("Đã thoát chương trình. Tạm biệt!");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại (0-3).");
                }
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số.");
                scanner.next(); // Xóa đầu vào không hợp lệ
                choice = -1; // Đặt choice khác 0 để tiếp tục vòng lặp
            }
        } while (choice != 0);

        scanner.close();
    }

    /**
     * Hiển thị menu cho người dùng.
     */
    private static void displayMenu() {
        System.out.println("\n================ MENU HÌNH VẼ ================");
        System.out.println("1. Vẽ hình chữ nhật");
        System.out.println("2. Vẽ tam giác vuông (4 góc khác nhau)");
        System.out.println("3. Vẽ tam giác cân");
        System.out.println("0. Thoát");
        System.out.println("==============================================");
        System.out.print("Vui lòng chọn chức năng (0-3): ");
    }

    // --- Xử lý nhập liệu cho các hàm ---

    private static void handlePrintRectangle(Scanner scanner) {
        try {
            System.out.print("Nhập chiều rộng (Width): ");
            int width = scanner.nextInt();
            System.out.print("Nhập chiều cao (Height): ");
            int height = scanner.nextInt();
            if (width > 0 && height > 0) {
                printRectangle(width, height);
            } else {
                System.out.println("Kích thước phải là số dương.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Chiều rộng/cao phải là số nguyên.");
            scanner.next();
        }
    }

    private static void handlePrintSquareTriangle(Scanner scanner) {
        try {
            System.out.print("Nhập kích thước cạnh góc vuông (Size): ");
            int size = scanner.nextInt();
            System.out.println("Chọn loại tam giác vuông:");
            System.out.println("  1: Trên-Trái (Top-Left)");
            System.out.println("  2: Trên-Phải (Top-Right)");
            System.out.println("  3: Dưới-Trái (Bottom-Left)");
            System.out.print("  4: Dưới-Phải (Bottom-Right): ");
            int type = scanner.nextInt();

            if (size > 0 && type >= 1 && type <= 4) {
                printSquareTriangle(size, type);
            } else {
                System.out.println("Kích thước hoặc loại tam giác không hợp lệ.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Đầu vào phải là số nguyên.");
            scanner.next();
        }
    }

    private static void handlePrintIsoscelesTriangle(Scanner scanner) {
        try {
            System.out.print("Nhập chiều cao tam giác cân (Height): ");
            int height = scanner.nextInt();
            if (height > 0) {
                printIsoscelesTriangle(height);
            } else {
                System.out.println("Chiều cao phải là số dương.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Chiều cao phải là số nguyên.");
            scanner.next();
        }
    }

    // --- Các hàm in hình ---

    /**
     * 1. In Hình Chữ Nhật
     */
    public static void printRectangle(int width, int height) {
        System.out.println("\n[Hình Chữ Nhật " + width + "x" + height + "]:");
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                System.out.print(SYMBOL);
            }
            System.out.println();
        }
    }

    /**
     * 2. In Tam Giác Vuông (4 loại)
     */
    public static void printSquareTriangle(int size, int type) {
        System.out.println("\n[Tam Giác Vuông Size=" + size + " | Loại " + type + "]:");

        //

        for (int i = 0; i < size; ++i) { // i là dòng (row index)
            for (int j = 0; j < size; ++j) { // j là cột (column index)
                boolean isSymbol = false;

                // Các điều kiện để in ký hiệu '*'
                if (type == 1) { // Trên-Trái (Top-Left): Ký hiệu tăng dần
                    isSymbol = (j <= i);
                } else if (type == 2) { // Trên-Phải (Top-Right): Ký hiệu lệch phải
                    isSymbol = (j >= size - 1 - i);
                } else if (type == 3) { // Dưới-Trái (Bottom-Left): Ký hiệu giảm dần
                    isSymbol = (j <= size - 1 - i);
                } else if (type == 4) { // Dưới-Phải (Bottom-Right): Ký hiệu lệch phải, giảm dần
                    isSymbol = (j >= i);
                }

                if (isSymbol) {
                    System.out.print(SYMBOL);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    /**
     * 3. In Tam Giác Cân
     */
    public static void printIsoscelesTriangle(int height) {
        System.out.println("\n[Tam Giác Cân Height=" + height + "]:");

        for (int i = 0; i < height; ++i) {
            // 1. In khoảng trắng để căn giữa (height - 1 - i) khoảng trắng
            for (int k = 0; k < height - 1 - i; ++k) {
                System.out.print(" ");
            }

            // 2. In ký hiệu * (2*i + 1) ký hiệu
            for (int j = 0; j < 2 * i + 1; ++j) {
                System.out.print(SYMBOL);
            }

            System.out.println();
        }
    }
}