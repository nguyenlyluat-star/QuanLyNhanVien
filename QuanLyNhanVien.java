import java.util.ArrayList;

public class QuanLyNhanVien implements IQuanLyNhanVien {

    private ArrayList<NhanVien> danhSach = new ArrayList<>();

    @Override
    public void themNhanVien(NhanVien nv) {
        danhSach.add(nv);
    }

    @Override
    public void xoaNhanVien(String ma) {
        danhSach.removeIf(nv -> nv.getMaNV().equalsIgnoreCase(ma));
    }

    @Override
    public void capNhatNhanVien(String ma, NhanVien nvMoi) {
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaNV().equalsIgnoreCase(ma)) {
                danhSach.set(i, nvMoi); 
                return;
            }
        }
    }

    @Override
    public NhanVien timKiemTheoMa(String ma) {
        for (NhanVien nv : danhSach) {
            if (nv.getMaNV().equalsIgnoreCase(ma)) return nv;
        }
        return null;
    }

    @Override
    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (NhanVien nv : danhSach) {
            System.out.println(nv);
        }
    }
}
