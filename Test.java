public class Test {
    public static void main(String[] args) {
        IQuanLyNhanVien ql = new QuanLyNhanVien();
        Menu menu = new Menu(ql);
        menu.chayMenu();
    }
}
