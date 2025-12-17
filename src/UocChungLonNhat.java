import java.util.Scanner;

public class UocChungLonNhat {
    public static void main(String[] args) {
        int a;
        int b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào số a: ");
        a = sc.nextInt();
        System.out.print("Nhập vào số b: ");
        b = sc.nextInt();
        a = Math.abs(a);
        b = Math.abs(b);
        if(a == 0 || b == 0){
            System.out.println("2 số không có ước chung lớn nhất. ");
        }
        while(a != b){
            if(a > b){
                a = a - b;
            }else b = b - a;
        }
        System.out.println("Ước chung lớn nhất của 2 số là: " + a);
    }
}
