import java.util.Scanner;

public class Phim {
    private String tenPhim;
    private String theLoai;
    private int thoiLuong;
    private int gioiHanTuoi;

    public Phim() {}

    public Phim(String tenPhim, String theLoai, int thoiLuong, int gioiHanTuoi) {
        this.tenPhim = tenPhim;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.gioiHanTuoi = gioiHanTuoi;
    }

    // getters / setters
    public String getTenPhim() { return tenPhim; }
    public void setTenPhim(String tenPhim) { this.tenPhim = tenPhim; }

    public String getTheLoai() { return theLoai; }
    public void setTheLoai(String theLoai) { this.theLoai = theLoai; }

    public int getThoiLuong() { return thoiLuong; }
    public void setThoiLuong(int thoiLuong) { this.thoiLuong = thoiLuong; }

    public int getGioiHanTuoi() { return gioiHanTuoi; }
    public void setGioiHanTuoi(int gioiHanTuoi) { this.gioiHanTuoi = gioiHanTuoi; }

    // Nhập dữ liệu dùng Scanner được truyền vào
    public void Nhap(Scanner sc) {
        System.out.print("Ten phim: ");
        tenPhim = sc.nextLine().trim();

        System.out.print("The loai: ");
        theLoai = sc.nextLine().trim();

        System.out.print("Thoi luong (phut): ");
        thoiLuong = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Gioi han tuoi: ");
        gioiHanTuoi = Integer.parseInt(sc.nextLine().trim());
    }

    public void Xuat() {
        System.out.println("Ten phim: " + tenPhim + " | The loai: " + theLoai +
                           " | Thoi luong: " + thoiLuong + " phut | Gioi han tuoi: " + gioiHanTuoi);
    }

    @Override
    public String toString() {
        return tenPhim + " (" + theLoai + ")";
    }
}