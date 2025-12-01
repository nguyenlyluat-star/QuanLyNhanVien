public class NhanVienBanHang extends NhanVien {

    private String khuVuc;
    private double doanhSo;
    private double hoaHong;

    public NhanVienBanHang() {}

    public NhanVienBanHang(String maNV, String hoTen, String gioiTinh,
            int namSinh, int soGioLam, double luongCoBan,
            String khuVuc, double doanhSo, double hoaHong) {

        super(maNV, hoTen, gioiTinh, namSinh, soGioLam, luongCoBan);
        this.khuVuc = khuVuc;
        this.doanhSo = doanhSo;
        this.hoaHong = hoaHong;
    }

    @Override
    public double tinhLuong() {
        luongTinh = luongCoBan + doanhSo * hoaHong + soGioLam * 15000;
        return luongTinh;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Khu vuc: " + khuVuc +
               ", Doanh so: " + doanhSo +
               ", Hoa hong: " + hoaHong;
    }
}
