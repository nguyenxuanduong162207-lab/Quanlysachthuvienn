public class SachThamKhao_Duong extends Sach_Duong {
    private double thue;

    public SachThamKhao_Duong(String ma, String ten, String tacGia, String nxb,
                        int nam, double gia, int soLuong, double thue) {
        super(ma, ten, tacGia, nxb, nam, gia, soLuong);
        setThue(thue);
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (thue < 0 || thue > 100) throw new IllegalArgumentException("Thue phai tu 0 den 100");
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getDonGia() * getSoLuong() * (1 + thue / 100);
    }

    @Override
    public String getLoaiSach() { return "STK"; }

    @Override
    public String toString() {
        return "[Sach_Duong tham khao] " + super.toString() + " | Thue: " + thue +
                "% | Thanh tien: " + String.format("%.0f", tinhThanhTien());
    }
}
