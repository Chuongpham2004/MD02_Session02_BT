import java.util.Scanner;

public class Bai2_TimSoNgayTrongThang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao mot so nguyen tu 1-12: ");
        int thang = scanner.nextInt();
        switch (thang) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("Thang " + thang + " co 31 ngay ");
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("Thang " + thang + " co 30 ngay ");
                break;

            case 2:
                System.out.println("Thang " + thang + " co 28 hoac 29 ngay ");
                break;

            default:
                System.out.println("Loi: So thang khong hop le");
                break;
        }
        scanner.close();
    }
}
