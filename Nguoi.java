import java.util.Scanner;

public abstract class Nguoi {
    protected String hoTen;
    protected String email;
    protected String cccd;

    public Nguoi() {}

    public Nguoi(String hoTen, String email, String cccd) {
        this.hoTen = hoTen;
        this.email = email;
        this.cccd = cccd;
    }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCccd() { return cccd; }
    public void setCccd(String cccd) { this.cccd = cccd; }

    // phương thức bắt buộc các lớp con phải override
    public abstract void Nhap(Scanner sc);
    public abstract void Xuat();
}

