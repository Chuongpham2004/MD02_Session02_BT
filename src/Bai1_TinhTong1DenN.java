import java.util.Scanner;
public class Bai1_TinhTong1DenN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao mot so nguyen duong n: ");
        int n = scanner.nextInt();
        if(n<=0){
            System.err.println("So nhap vao khong hop le!");
        }
        int sum = 0;
        for(int i=1;i<=n;i++){
            sum+=i;
        }

        System.out.printf("Tong tu 1 den %d la: %d",n,sum);
        scanner.close();
    }
}
