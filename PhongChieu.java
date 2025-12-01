import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhongChieu {
    private String maPhong;
    private String loaiPhong;
    private List<Ghe> dsGhe = new ArrayList<>();

    public PhongChieu() {}

    public PhongChieu(String maPhong, String loaiPhong) {
        this.maPhong = maPhong;
        this.loaiPhong = loaiPhong;
    }

    public String getMaPhong() { return maPhong; }
    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }

    public String getLoaiPhong() { return loaiPhong; }
    public void setLoaiPhong(String loaiPhong) { this.loaiPhong = loaiPhong; }

    public List<Ghe> getDsGhe() { return dsGhe; }

    public void addGhe(Ghe g) { dsGhe.add(g); }

    public void Nhap(Scanner sc) {
        System.out.print("Mã phòng: ");
        maPhong = sc.nextLine().trim();

        System.out.print("Loại phòng (2D/3D/IMAX): ");
        loaiPhong = sc.nextLine().trim();

        System.out.print("Số ghế muốn tạo: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            System.out.print("Số ghế " + i + ": ");
            String so = sc.nextLine().trim();
            System.out.print("Loại ghế (THUONG/VIP): ");
            String loai = sc.nextLine().trim();
            dsGhe.add(new Ghe(so, loai));
        }
    }

    public void Xuat() {
        System.out.println("Phòng: " + maPhong + " | " + loaiPhong + " | Số ghế: " + dsGhe.size());
        for (Ghe g : dsGhe) g.Xuat();
    }
}
