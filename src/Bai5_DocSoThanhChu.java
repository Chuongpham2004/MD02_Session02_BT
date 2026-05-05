import java.util.Scanner;

public class Bai5_DocSoThanhChu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào một số nguyên có 3 chữ số (từ 100 đến 999): ");
        int n = Integer.parseInt(scanner.nextLine());

        // Kiểm tra xem người dùng có nhập đúng 3 chữ số không
        if (n < 100 || n > 999) {
            System.out.println("-> Số không hợp lệ! Vui lòng nhập số từ 100 đến 999.");
        } else {
            // Bước 1: Tách các chữ số
            int tram = n / 100;
            int chuc = (n / 10) % 10;
            int donVi = n % 10;

            String docTram = "";
            String docChuc = "";
            String docDonVi = "";

            switch (tram) {
                case 1:
                    docTram = "Một trăm";
                    break;
                case 2:
                    docTram = "Hai trăm";
                    break;
                case 3:
                    docTram = "Ba trăm";
                    break;
                case 4:
                    docTram = "Bốn trăm";
                    break;
                case 5:
                    docTram = "Năm trăm";
                    break;
                case 6:
                    docTram = "Sáu trăm";
                    break;
                case 7:
                    docTram = "Bảy trăm";
                    break;
                case 8:
                    docTram = "Tám trăm";
                    break;
                case 9:
                    docTram = "Chín trăm";
                    break;
            }
            switch (chuc) {
                case 0:
                    // Nếu hàng chục là 0 và hàng đơn vị khác 0 -> Đọc là "lẻ"
                    if (donVi!=0) {
                        docChuc = "lẻ";
                    }
                    break;
                case 1:
                    docChuc = "mười";
                    break;
                case 2:
                    docChuc = "hai mươi";
                    break;
                case 3:
                    docChuc = "ba mươi";
                    break;
                case 4:
                    docChuc = "bốn mươi";
                    break;
                case 5:
                    docChuc = "năm mươi";
                    break;
                case 6:
                    docChuc = "sáu mươi";
                    break;
                case 7:
                    docChuc = "bảy mươi";
                    break;
                case 8:
                    docChuc = "tám mươi";
                    break;
                case 9:
                    docChuc = "chín mươi";
                    break;
            }

            // --- BƯỚC 4: XỬ LÝ HÀNG ĐƠN VỊ ---
            switch (donVi) {
                case 0:
                    // Nếu đơn vị là 0 thì không đọc gì thêm
                    break;
                case 1:
                    if (chuc == 0 || chuc == 1) {
                        docDonVi = "một"; // 101 -> lẻ một, 111 -> mười một
                    } else {
                        docDonVi = "mốt"; // 121 -> hai mươi mốt
                    }
                    break;
                case 2:
                    docDonVi = "hai";
                    break;
                case 3:
                    docDonVi = "ba";
                    break;
                case 4:
                    docDonVi = "bốn";
                    break;
                case 5:
                    if (chuc == 0) {
                        docDonVi = "năm"; // 105 -> lẻ năm
                    } else {
                        docDonVi = "lăm"; // 115 -> mười lăm, 125 -> hai mươi lăm
                    }
                    break;
                case 6:
                    docDonVi = "sáu";
                    break;
                case 7:
                    docDonVi = "bảy";
                    break;
                case 8:
                    docDonVi = "tám";
                    break;
                case 9:
                    docDonVi = "chín";
                    break;
            }

            // --- BƯỚC 5: GHÉP CHUỖI VÀ IN KẾT QUẢ ---
            // Nối 3 chuỗi lại. Hàm replaceAll và trim để xóa các dấu cách thừa nếu có
            String ketQua = (docTram + " " + docChuc + " " + docDonVi).replaceAll("\\s+", " ").trim();
            System.out.println("-> Đọc là: " + ketQua);
        }

        scanner.close();
    }
}