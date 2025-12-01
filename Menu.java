import java.util.Scanner;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private IQuanLyNhanVien ql;

    public Menu(IQuanLyNhanVien ql) {
        this.ql = ql;
    }

    public void hienThiMenu() {
        System.out.println("\n--- MENU QUAN LY NHAN VIEN ---");
        System.out.println("1. Them nhan vien");
        System.out.println("2. Cap nhat thong tin nhan vien");
        System.out.println("3. Cap nhat phong ban (NV van phong)");
        System.out.println("4. Tinh luong nhan vien");
        System.out.println("5. Kiem tra ca lam");
        System.out.println("6. Xoa nhan vien");
        System.out.println("7. Hien thi tat ca");
        System.out.println("8. Tim kiem nhan vien theo ma");
        System.out.println("0. Thoat");
    }

    public void chayMenu() {
        int chon;
        do {
            hienThiMenu();
            System.out.print("Nhap lua chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1 -> themNhanVien();
                case 2 -> capNhat();
                case 3 -> capNhatPhongBanMenu();
                case 4 -> tinhLuong();
                case 5 -> kiemTraCaLamMenu();
                case 6 -> xoaNhanVien();
                case 7 -> ql.hienThiTatCa();
                case 8 -> timKiem();
                case 0 -> System.out.println("Thoat!");
                default -> System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }

    private void themNhanVien() {
        System.out.println("1. Nhan vien van phong");
        System.out.println("2. Nhan vien ban hang");
        System.out.print("Chon loai: ");
        int loai = Integer.parseInt(sc.nextLine());

        NhanVien nv = nhapThongTin(loai);
        ql.themNhanVien(nv);
    }

    private void xoaNhanVien() {
        System.out.print("Nhap ma nhan vien can xoa: ");
        ql.xoaNhanVien(sc.nextLine());
    }

    private void capNhat() {
        System.out.print("Nhap ma nhan vien can cap nhat: ");
        String ma = sc.nextLine();

        System.out.println("1. Nhan vien van phong");
        System.out.println("2. Nhan vien ban hang");
        System.out.print("Chon loai moi: ");
        int loai = Integer.parseInt(sc.nextLine());

        NhanVien nvMoi = nhapThongTin(loai);
        ql.capNhatNhanVien(ma, nvMoi);
    }

    private void timKiem() {
        System.out.print("Nhap ma: ");
        NhanVien nv = ql.timKiemTheoMa(sc.nextLine());
        if (nv == null) System.out.println("Khong tim thay!");
        else System.out.println(nv);
    }

    private void tinhLuong() {
        System.out.print("Nhap ma nhan vien can tinh luong: ");
        String ma = sc.nextLine();

        NhanVien nv = ql.timKiemTheoMa(ma);
        if (nv == null) {
            System.out.println("Khong tim thay nhan vien!");
            return;
        }

        double luong = nv.tinhLuong();
        nv.setLuongTinh(luong);

        System.out.println("=> Luong cua " + nv.getHoTen() + " la: " + luong);
    }

    private void kiemTraCaLamMenu() {
        System.out.print("Nhap ma nhan vien: ");
        String ma = sc.nextLine();
        NhanVien nv = ql.timKiemTheoMa(ma);
        if (nv == null) {
            System.out.println("Khong tim thay nhan vien!");
            return;
        }

        System.out.print("Nhap gio lam: ");
        int gio = Integer.parseInt(sc.nextLine());

        boolean hopLe = nv.kiemTraCaLam(gio);
        System.out.println("Gio lam " + (hopLe ? "hop le" : "khong hop le"));
    }

    private void capNhatPhongBanMenu() {
        System.out.print("Nhap ma nhan vien van phong: ");
        String ma = sc.nextLine();
        NhanVien nv = ql.timKiemTheoMa(ma);

        if (nv == null) {
            System.out.println("Khong tim thay nhan vien!");
            return;
        }

        if (nv instanceof NhanVienVanPhong) {
            System.out.print("Nhap phong ban moi: ");
            String pb = sc.nextLine();
            nv.capNhatPhongBan(pb);
            System.out.println("Cap nhat phong ban thanh cong!");
        } else {
            System.out.println("Nhan vien nay khong co phong ban!");
        }
    }

    private NhanVien nhapThongTin(int loai) {
        System.out.print("Ma NV: ");
        String ma = sc.nextLine();
        System.out.print("Ten: ");
        String ten = sc.nextLine();
        System.out.print("Gioi tinh: ");
        String gt = sc.nextLine();
        System.out.print("Nam sinh: ");
        int ns = Integer.parseInt(sc.nextLine());
        System.out.print("So gio lam: ");
        int gio = Integer.parseInt(sc.nextLine());
        System.out.print("Luong co ban: ");
        double lcb = Double.parseDouble(sc.nextLine());

        if (loai == 1) {
            System.out.print("Phong ban: ");
            String pb = sc.nextLine();
            System.out.print("Chuc vu: ");
            String cv = sc.nextLine();
            System.out.print("He so luong: ");
            double hsl = Double.parseDouble(sc.nextLine());

            return new NhanVienVanPhong(ma, ten, gt, ns, gio, lcb, pb, cv, hsl);
        } else {
            System.out.print("Khu vuc: ");
            String kv = sc.nextLine();
            System.out.print("Doanh so: ");
            double ds = Double.parseDouble(sc.nextLine());
            System.out.print("Hoa hong: ");
            double hh = Double.parseDouble(sc.nextLine());

            return new NhanVienBanHang(ma, ten, gt, ns, gio, lcb, kv, ds, hh);
        }
    }
}
