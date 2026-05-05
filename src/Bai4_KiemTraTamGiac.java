import java.util.Scanner;

public class Bai4_KiemTraTamGiac {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so nguyen duong thu nhat: ");
        int a = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhap so nguyen duong thu hai: ");
        int b = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhap so nguyen duong thu ba: ");
        int c = Integer.parseInt(scanner.nextLine());

        boolean laTamGiacHopLe = (a > 0 && b > 0 && c > 0) && (a + b > c) && (a + c > b) && (c + b > a);

        if (laTamGiacHopLe) {
            System.out.printf("Ba canh %d, %d, %d co the tao thanh mot tam giac\n", a, b, c);

            if (a == b && b == c) {
                System.out.println("Day la tam giac deu");
            } else if (a == b || a == c || b == c) {
                System.out.println("Day la tam giac can");
            } else if ((a * a == b * b + c * c) || (b * b == a * a + c * c) || (c * c == a * a + b * b)) {
                System.out.println("Day la tam giac vuong");
            } else {
                System.out.println("Day la tam giac thuong");
            }
        } else {
            System.out.printf("Ba canh %d,%d,%d khong the tao thanh mot tam giac", a, b, c);
        }
        scanner.close();
    }
}
