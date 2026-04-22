import java.util.Scanner;
public class Bai3_TongCacChuSo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so nguyen: ");
        int n = scanner.nextInt();
        //Neu la so am, chuyen no thanh so duong

        n= Math.abs(n);
        int tong  = 0;
        while(n>0){
            int chuSoCuoi = n % 10;
            tong += chuSoCuoi;
            n /= 10;
        }
        System.out.println("Tong cac chu so la: " + tong);
        scanner.close();
    }
}
