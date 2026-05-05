import java.util.Scanner;

public class Bai6_InCacSoArmstrong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        while (true) {
            System.out.println("Nhap vao mot so nguyen duong n: ");
            n = Integer.parseInt(scanner.nextLine());

            if (n > 0) {
                break;
            } else {
                System.out.println("So nhap vao khong hop le, vui long nhap lai!");
            }
        }

        for (int i = 0; i <= n; i++) {
            int tempForCount = i;
            int tempForSum = i;

            int k = 0;
            while (tempForCount > 0) {
                tempForCount /= 10;
                k++;
            }

            int tong = 0;
            while (tempForSum > 0) {
                int chuSoCuoi = tempForSum % 10;
                tong += (int) Math.pow(chuSoCuoi, k);
                tempForSum /= 10;
            }
            if (tong == i) {
                System.out.println(i);
            }
        }
        scanner.close();
    }
}
