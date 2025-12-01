import java.util.Scanner;

public class KhachHang extends Nguoi {

    public KhachHang() {
        super();
    }

    public KhachHang(String hoTen, String email, String cccd) {
        super(hoTen, email, cccd);
    }

    @Override
    public void Nhap(Scanner sc) {
        System.out.print("Nhập tên khách hàng: ");
        hoTen = sc.nextLine();

        System.out.print("Email: ");
        email = sc.nextLine();

        System.out.print("CCCD: ");
        cccd = sc.nextLine();
    }

    @Override
    public void Xuat() {
        System.out.println("---- THÔNG TIN KHÁCH HÀNG ----");
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Email: " + email);
        System.out.println("CCCD: " + cccd);
    }
}
