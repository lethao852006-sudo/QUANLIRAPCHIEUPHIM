import java.io.*;
import java.util.*;

public class RapManager implements IReadWrite {
    private List<Phim> dsPhim = new ArrayList<>();
    private List<PhongChieu> dsPhong = new ArrayList<>();
    private List<SuatChieu> dsSuatChieu = new ArrayList<>();
    private List<DatVe> dsDatVe = new ArrayList<>();
    private List<NhanVien> dsNhanVien = new ArrayList<>();
    private List<KhachHang> dsKhachHang = new ArrayList<>();

    // Phim
    public void themPhim(Phim p) { dsPhim.add(p); System.out.println("Đa them phim."); }
    public List<Phim> getDsPhim() { return dsPhim; }

    public void hienThiPhim() {
        if (dsPhim.isEmpty()) { System.out.println("Chua co phim."); return; }
        System.out.println("=== DANH SACH PHIM ===");
        for (int i=0;i<dsPhim.size();i++) {
            System.out.print((i+1)+". ");
            dsPhim.get(i).Xuat();
        }
    }

    // Xoá phim kèm vé và suất chiếu
public void xoaPhimTheoTen(String tenPhim) {

    // Tìm phim cần xoá
    Phim found = null;
    for (Phim p : dsPhim) {
        if (p.getTenPhim().equalsIgnoreCase(tenPhim)) {
            found = p;
            break;
        }
    }

    if (found == null) {
        System.out.println("Khong tim thay phim.");
        return;
    }

    // ============================
    // Xoá các vé thuộc các suất chiếu của phim này
    // ============================
    for (int i = 0; i < dsDatVe.size(); i++) {
        DatVe dv = dsDatVe.get(i);
        if (dv.getSuatChieu() != null && dv.getSuatChieu().getPhim() == found) {
            dsDatVe.remove(i);
            i--; // tránh bỏ sót phần tử
        }
    }

    // ============================
    // Xoá các suất chiếu của phim này
    // ============================
    for (int i = 0; i < dsSuatChieu.size(); i++) {
        SuatChieu sc = dsSuatChieu.get(i);
        if (sc.getPhim() == found) {
            dsSuatChieu.remove(i);
            i--;
        }
    }

    // ============================
    // Xoá phim
    // ============================
    dsPhim.remove(found);

    System.out.println("Da xoa phim va tat ca ve/suat lien quan.");
}

    // Phòng chiếu
    public void themPhong(PhongChieu p) { dsPhong.add(p); System.out.println("Da them phong."); }
    public List<PhongChieu> getDsPhong() { return dsPhong; }
    public void hienThiPhong() {
        if (dsPhong.isEmpty()) { System.out.println("Chua co phong."); return; }
        System.out.println("=== DANH SACH PHONG ===");
        for (PhongChieu p : dsPhong) p.Xuat();
    }

    // Suất chiếu
    public void themSuatChieu(SuatChieu s) { dsSuatChieu.add(s); System.out.println("Da them suat chieu."); }
    public List<SuatChieu> getDsSuatChieu() { return dsSuatChieu; }
    public void hienThiSuatChieu() {
        if (dsSuatChieu.isEmpty()) { System.out.println("Chua co suat chieu."); return; }
        System.out.println("=== DANH SACH SUAT CHIEU ===");
        for (SuatChieu s : dsSuatChieu) s.Xuat();
    }

    // Đặt vé
    public void themDatVe(DatVe dv) {
        dsDatVe.add(dv);
        System.out.println("Dat ve thanh cong.");
    }
    public List<DatVe> getDsDatVe() { return dsDatVe; }
    public void hienThiDatVe() {
        if (dsDatVe.isEmpty()) { System.out.println("Chua co don dat ve."); return; }
        for (DatVe dv : dsDatVe) dv.Xuat();
    }

    // Thống kê: số vé theo phim
    public void thongKeSoVeTheoPhim() {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (DatVe dv : dsDatVe) {
            String ten = dv.getSuatChieu().getPhim().getTenPhim();
            map.put(ten, map.getOrDefault(ten, 0) + dv.getDsVe().size());
        }
        System.out.println("=== THONG KE VE THEO PHIM===");
        for (Map.Entry<String,Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue() + " vé");
        }
    }

    // Khách hàng & nhân viên (đơn giản)
    public void themNhanVien(NhanVien nv) { dsNhanVien.add(nv); }
    public void themKhachHang(KhachHang kh) { dsKhachHang.add(kh); }
}

