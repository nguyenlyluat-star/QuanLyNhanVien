public class NhanVienVanPhong extends NhanVien {

    private String phongBan;
    private String chucVu;
    private double heSoLuong;

    public NhanVienVanPhong() {}

    public NhanVienVanPhong(String maNV, String hoTen, String gioiTinh,
            int namSinh, int soGioLam, double luongCoBan,
            String phongBan, String chucVu, double heSoLuong) {

        super(maNV, hoTen, gioiTinh, namSinh, soGioLam, luongCoBan);
        this.phongBan = phongBan;
        this.chucVu = chucVu;
        this.heSoLuong = heSoLuong;
    }

    @Override
    public double tinhLuong() {
        luongTinh = luongCoBan * heSoLuong + soGioLam * 20000;
        return luongTinh;
    }

    @Override
    public void capNhatPhongBan(String phongBan) {
        this.phongBan = phongBan;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Phong ban: " + phongBan +
               ", Chuc vu: " + chucVu +
               ", He so luong: " + heSoLuong;
    }
}
