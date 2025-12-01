import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DatVe {
    private KhachHang khachHang;
    private SuatChieu suatChieu;
    private List<Ve> dsVe = new ArrayList<>();
    private double thanhTien;
    private IThanhToan hinhThucTT;

    public DatVe() {}

    public DatVe(KhachHang khachHang, SuatChieu suatChieu, IThanhToan hinhThucTT) {
        this.khachHang = khachHang;
        this.suatChieu = suatChieu;
        this.hinhThucTT = hinhThucTT;
    }

    public KhachHang getKhachHang() { return khachHang; }
    public SuatChieu getSuatChieu() { return suatChieu; }
    public List<Ve> getDsVe() { return dsVe; }
    public double getThanhTien() { return thanhTien; }

    // Nhập đặt vé: chọn suất chiếu từ dsSuatChieu
    public void Nhap(Scanner sc, java.util.List<SuatChieu> dsSuatChieu) {
        System.out.println("Nhập thông tin khách hàng:");
        KhachHang kh = new KhachHang();
        kh.Nhap(sc);
        this.khachHang = kh;

        if (dsSuatChieu == null || dsSuatChieu.isEmpty()) {
            System.out.println("Hiện chưa có suất chiếu.");
            return;
        }

        System.out.println("Chọn suất chiếu theo STT:");
        for (int i = 0; i < dsSuatChieu.size(); i++) {
            System.out.println((i+1) + ". " + dsSuatChieu.get(i).getMaSC() + " | " +
                               dsSuatChieu.get(i).getPhim().getTenPhim() + " | " +
                               dsSuatChieu.get(i).getThoiGian());
        }
        System.out.print("Nhập STT suất chiếu: ");
        int stt = Integer.parseInt(sc.nextLine().trim());
        if (stt < 1 || stt > dsSuatChieu.size()) {
            System.out.println("STT không hợp lệ.");
            return;
        }
        this.suatChieu = dsSuatChieu.get(stt - 1);

        System.out.print("Nhập số lượng vé muốn đặt: ");
        int sl = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= sl; i++) {
            System.out.println("Vé thứ " + i);
            System.out.print("Mã vé: ");
            String ma = sc.nextLine().trim();
            System.out.print("Chọn số ghế (ví dụ A1): ");
            String soghe = sc.nextLine().trim();

            // tìm ghế trong phòng của suất chiếu
            Ghe ghe = null;
            for (Ghe g : this.suatChieu.getPhongChieu().getDsGhe()) {
                if (g.getSoGhe().equalsIgnoreCase(soghe)) {
                    ghe = g;
                    break;
                }
            }
            if (ghe == null) {
                System.out.println("Ghế không tồn tại, vé này bỏ qua.");
            } else {
                System.out.print("Giá vé: ");
                double gia = Double.parseDouble(sc.nextLine().trim());
                Ve v = new Ve(ma, ghe, gia);
                dsVe.add(v);
            }
        }

        System.out.println("Chọn hình thức thanh toán: 1. Tiền mặt  2. EWallet");
        System.out.print("Chọn: ");
        int ht = Integer.parseInt(sc.nextLine().trim());
        if (ht == 2) hinhThucTT = new ThanhToanEWallet();
        else hinhThucTT = new ThanhToanTienMat();

        TinhTien();
    }

    public double TinhTien() {
        double sum = 0;
        for (Ve v : dsVe) sum += v.getGia();
        if (hinhThucTT != null) thanhTien = hinhThucTT.pay(sum);
        else thanhTien = sum;
        return thanhTien;
    }

    public void Xuat() {
        System.out.println("=== HOA DON DAT VE ===");
        if (khachHang != null) khachHang.Xuat();
        if (suatChieu != null) suatChieu.Xuat();
        System.out.println("Danh sach ve:");
        for (Ve v : dsVe) v.xuat();
        System.out.println("Thanh tien: " + thanhTien);
    }
}
