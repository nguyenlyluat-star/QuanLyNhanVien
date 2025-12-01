public interface IQuanLyNhanVien {
    void themNhanVien(NhanVien nv);
    void xoaNhanVien(String ma);
    void capNhatNhanVien(String ma, NhanVien nvMoi);
    NhanVien timKiemTheoMa(String ma);
    void hienThiTatCa();
}
