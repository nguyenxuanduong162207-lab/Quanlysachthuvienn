public class SachGiaoKhoa_Duong extends Sach_Duong {
    private String tinhTrang;

    public SachGiaoKhoa_Duong(String ma, String ten, String tacGia, String nxb,
                        int nam, double gia, int soLuong, String tinhTrang) {
        super(ma, ten, tacGia, nxb, nam, gia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || tinhTrang.trim().isEmpty())
            throw new IllegalArgumentException("Tinh trang khong duoc rong");
        this.tinhTrang = tinhTrang.trim();
    }

    @Override
    public double tinhThanhTien() {
        return getDonGia() * getSoLuong() * (tinhTrang.equalsIgnoreCase("Moi") ? 1 : 0.5);
    }

    @Override
    public String getLoaiSach() { return "SGK"; }

    @Override
    public String toString() {
        return "[Sach_Duong giao khoa] " + super.toString() + " | Tinh trang: " + tinhTrang +
                " | Thanh tien: " + String.format("%.0f", tinhThanhTien());
    }
}
