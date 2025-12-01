import java.util.Scanner;

public class NhanVien extends Nguoi {
    private String chucVu;
    private double luong;

    public NhanVien() {
        super();
    }

    public NhanVien(String hoTen, String email, String cccd, String chucVu, double luong) {
        super(hoTen, email, cccd);
        this.chucVu = chucVu;
        this.luong = luong;
    }

    public String getChucVu() { return chucVu; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }

    public double getLuong() { return luong; }
    public void setLuong(double luong) { this.luong = luong; }

    @Override
    public void Nhap(Scanner sc) {
        System.out.print("Nhap ten nhan vien: ");
        hoTen = sc.nextLine();

        System.out.print("Email: ");
        email = sc.nextLine();

        System.out.print("CCCD: ");
        cccd = sc.nextLine();

        System.out.print("Chuc vu: ");
        chucVu = sc.nextLine();

        System.out.print("Luong: ");
        luong = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void Xuat() {
        System.out.println("---- THÔNG TIN NHAN VIEN ----");
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Email: " + email);
        System.out.println("CCCD: " + cccd);
        System.out.println("Chuc vu: " + chucVu);
        System.out.println("Luong: " + luong);
    }
}

