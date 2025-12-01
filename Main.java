import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static RapManager rm = new RapManager();

    public static void main(String[] args) {
        System.out.println("=== HE THONG QUAN LI RAP PHIM ===");
        int choice;
        do {
            showMainMenu();
            choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1 -> menuPhim();
                case 2 -> menuPhong();
                case 3 -> menuSuatChieu();
                case 4 -> menuDatVe();
                case 5 -> rm.thongKeSoVeTheoPhim();
                case 0 -> System.out.println("Ket thuc chuong trinh.");
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 0);

        // Không đóng scanner ở đây nếu muốn tiếp tục dùng System.in sau; chương trình kết thúc thì có thể đóng.
        sc.close();
    }

    private static void showMainMenu() {
        System.out.println("\n----- MENU CHINH -----");
        System.out.println("1.Quan ly phim");
        System.out.println("2. Quan ly phong chieu");
        System.out.println("3. Quan ly suat chieu");
        System.out.println("4. Dat ve/xem ve");
        System.out.println("5. Thong ke ve theo phim");
        System.out.println("0. Thoat");
        System.out.print("Chon: ");
    }

    // ===== MENU PHIM =====
    private static void menuPhim() {
        int c;
        do {
            System.out.println("\n--- QUAN LY PHIM---");
            System.out.println("1. Them phim");
            System.out.println("2. Xem danh sach phim");
            System.out.println("3. Xoa phim (theo ten)");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            c = Integer.parseInt(sc.nextLine().trim());
            switch (c) {
                case 1 -> {
                    Phim p = new Phim();
                    p.Nhap(sc);
                    rm.themPhim(p);
                }
                case 2 -> rm.hienThiPhim();
                case 3 -> {
                    System.out.print("Nhap ten phim cang xoa: ");
                    String ten = sc.nextLine().trim();
                    rm.xoaPhimTheoTen(ten);
                }
                case 0 -> {}
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (c != 0);
    }

    // ===== MENU PHÒNG =====
    private static void menuPhong() {
        int c;
        do {
            System.out.println("\n--- QUAN LY PHONG CHIEU ---");
            System.out.println("1. Them Phong");
            System.out.println("2. Xem phong");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            c = Integer.parseInt(sc.nextLine().trim());
            switch (c) {
                case 1 -> {
                    PhongChieu pc = new PhongChieu();
                    pc.Nhap(sc);
                    rm.themPhong(pc);
                }
                case 2 -> rm.hienThiPhong();
                case 0 -> {}
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (c != 0);
    }

    // ===== MENU SUẤT CHIẾU =====
    private static void menuSuatChieu() {
        int c;
        do {
            System.out.println("\n--- QUAN LY SUAT CHIEU ---");
            System.out.println("1. Them suat chieu");
            System.out.println("2. Xem suat chieu");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            c = Integer.parseInt(sc.nextLine().trim());
            switch (c) {
                case 1 -> {
                    SuatChieu scNew = new SuatChieu();
                    // Nhập cơ bản (chọn phim), SuatChieu.Nhap nhận dsPhim
                    scNew.Nhap(sc, rm.getDsPhim());
                    if (scNew.getPhim() == null) {
                        System.out.println("Tao suat chieu that bai (phim chua duoc chon).");
                        break;
                    }
                    // chọn phòng có sẵn
                    if (rm.getDsPhong().isEmpty()) {
                        System.out.println("Chua co phong.Hay tao phong truoc");
                        break;
                    }
                    System.out.println("Chon phong theo STT:");
                    for (int i=0;i<rm.getDsPhong().size();i++) {
                        System.out.println((i+1) + ". " + rm.getDsPhong().get(i).getMaPhong());
                    }
                    System.out.print("Nhập STT phòng: ");
                    int stt = Integer.parseInt(sc.nextLine().trim());
                    if (stt < 1 || stt > rm.getDsPhong().size()) {
                        System.out.println("STT phong khong hop le.");
                        break;
                    }
                    scNew.setPhongChieu(rm.getDsPhong().get(stt - 1));
                    rm.themSuatChieu(scNew);
                }
                case 2 -> rm.hienThiSuatChieu();
                case 0 -> {}
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (c != 0);
    }

    // ===== MENU ĐẶT VÉ =====
    private static void menuDatVe() {
        int c;
        do {
            System.out.println("\n--- DAT VE ---");
            System.out.println("1. Tao don dat ve (dat moi)");
            System.out.println("2. Xem tat ca don dat ve");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            c = Integer.parseInt(sc.nextLine().trim());
            switch (c) {
                case 1 -> {
                    DatVe dv = new DatVe();
                    dv.Nhap(sc, rm.getDsSuatChieu());
                    if (dv.getSuatChieu() != null && !dv.getDsVe().isEmpty()) {
                        rm.themDatVe(dv);
                    } else {
                        System.out.println("Dat ve that bai (thieu suat chieu hoac ve).");
                    }
                }
                case 2 -> rm.hienThiDatVe();
                case 0 -> {}
                default -> System.out.println("Lua chon khong hop le");
            }
        } while (c != 0);
    }
}
