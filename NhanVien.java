public abstract class NhanVien implements ILuong, IKiemTra {
    protected String maNV;
    protected String hoTen;
    protected String gioiTinh;
    protected int namSinh;
    protected int soGioLam;
    protected double luongCoBan;
    protected double luongTinh = 0;

    public NhanVien() {}

    public NhanVien(String maNV, String hoTen, String gioiTinh,
                    int namSinh, int soGioLam, double luongCoBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.namSinh = namSinh;
        this.soGioLam = soGioLam;
        this.luongCoBan = luongCoBan;
    }

    public String getMaNV() { return maNV; }
    public String getHoTen() { return hoTen; }
    public double getLuongTinh() { return luongTinh; }
    public void setLuongTinh(double luong) { this.luongTinh = luong; }

    @Override
    public boolean kiemTraCaLam(int gio) {
        return gio >= 0 && gio <= 24;
    }

    @Override
    public void capNhatPhongBan(String phongBan) {} 

    @Override
    public String toString() {
        return "Ma NV: " + maNV +
               ", Ho ten: " + hoTen +
               ", Gioi tinh: " + gioiTinh +
               ", Nam sinh: " + namSinh +
               ", So gio lam: " + soGioLam +
               ", Luong co ban: " + luongCoBan +
               ", Luong tinh: " + luongTinh;
    }
}
