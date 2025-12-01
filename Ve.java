public class Ve {
    private String maVe;
    private Ghe ghe;
    private double gia;

    public Ve() {}

    public Ve(String maVe, Ghe ghe, double gia) {
        this.maVe = maVe;
        this.ghe = ghe;
        this.gia = gia;
    }

    public String getMaVe() { return maVe; }
    public void setMaVe(String maVe) { this.maVe = maVe; }

    public Ghe getGhe() { return ghe; }
    public void setGhe(Ghe ghe) { this.ghe = ghe; }

    public double getGia() { return gia; }
    public void setGia(double gia) { this.gia = gia; }

    public void xuat() {
        System.out.println(
            "Ve: " + maVe +
            " | Ghe: " + (ghe != null ? ghe.getSoGhe() : "null") +
            " | Gia: " + gia
        );
    }
}
