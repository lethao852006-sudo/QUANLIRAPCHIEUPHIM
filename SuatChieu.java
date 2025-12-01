import java.util.List;
import java.util.Scanner;

public class SuatChieu {
    private String maSC;
    private String thoiGian; // dạng "2025-12-01 18:00" hoặc "18:00 01-12-2025"
    private Phim phim;
    private PhongChieu phongChieu;

    public SuatChieu() {}

    public SuatChieu(String maSC, String thoiGian, Phim phim, PhongChieu phongChieu) {
        this.maSC = maSC;
        this.thoiGian = thoiGian;
        this.phim = phim;
        this.phongChieu = phongChieu;
    }

    public String getMaSC() { return maSC; }
    public void setMaSC(String maSC) { this.maSC = maSC; }

    public String getThoiGian() { return thoiGian; }
    public void setThoiGian(String thoiGian) { this.thoiGian = thoiGian; }

    public Phim getPhim() { return phim; }
    public void setPhim(Phim phim) { this.phim = phim; }

    public PhongChieu getPhongChieu() { return phongChieu; }
    public void setPhongChieu(PhongChieu phongChieu) { this.phongChieu = phongChieu; }

    // Nhập suất chiếu: cần truyền danh sách phim để chọn
    public void Nhap(Scanner sc, List<Phim> dsPhim) {
        System.out.print("Mã suất chiếu: ");
        maSC = sc.nextLine().trim();

        System.out.print("Thời gian (ví dụ 2025-12-01 18:00): ");
        thoiGian = sc.nextLine().trim();

        // Chọn phim từ dsPhim
        if (dsPhim == null || dsPhim.isEmpty()) {
            System.out.println("Danh sách phim rỗng, hãy thêm phim trước.");
            phim = null;
            return;
        }
        System.out.println("Chọn phim theo STT:");
        for (int i = 0; i < dsPhim.size(); i++) {
            System.out.println((i+1) + ". " + dsPhim.get(i).getTenPhim());
        }
        System.out.print("Nhập STT phim: ");
        int stt = Integer.parseInt(sc.nextLine().trim());
        if (stt < 1 || stt > dsPhim.size()) {
            System.out.println("STT không hợp lệ.");
            phim = null;
        } else {
            phim = dsPhim.get(stt - 1);
        }
        // PhongChieu sẽ được set từ RapManager / Main sau khi tạo
    }

    public void Xuat() {
        String tenPhim = (phim != null) ? phim.getTenPhim() : "Chưa gán phim";
        String phong = (phongChieu != null) ? phongChieu.getMaPhong() : "Chưa gán phòng";
        System.out.println("Suất: " + maSC + " | Phim: " + tenPhim + " | Phòng: " + phong + " | Thời gian: " + thoiGian);
    }
}
