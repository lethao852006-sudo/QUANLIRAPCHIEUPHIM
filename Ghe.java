public class Ghe {
    private String soGhe;
    private String loaiGhe; // THUONG, VIP,...

    public Ghe() {}

    public Ghe(String soGhe, String loaiGhe) {
        this.soGhe = soGhe;
        this.loaiGhe = loaiGhe;
    }

    public String getSoGhe() { return soGhe; }
    public void setSoGhe(String soGhe) { this.soGhe = soGhe; }

    public String getLoaiGhe() { return loaiGhe; }
    public void setLoaiGhe(String loaiGhe) { this.loaiGhe = loaiGhe; }

    public void Xuat() {
        System.out.println("Ghế: " + soGhe + " | Loại: " + loaiGhe);
    }

    @Override
    public String toString() {
        return soGhe + " (" + loaiGhe + ")";
    }
}

