public class SoNguyenToNhoHon100 {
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
            System.out.println("Các số nguyên tố nhỏ hơn 100 là:");

            int N = 2;

            while (N < 100) {
                if (isPrime(N)) {
                    System.out.print(N + " ");
                }

                N++;
            }

            System.out.println();
        }
    }
