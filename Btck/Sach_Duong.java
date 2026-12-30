public abstract class Sach_Duong implements ITinhTien_Duong {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach_Duong(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                int namXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setTacGia(tacGia);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) throw new IllegalArgumentException("Ma sach khong duoc rong");
        this.maSach = maSach.trim();
    }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) throw new IllegalArgumentException("Ten sach khong duoc rong");
        this.tenSach = tenSach.trim();
    }

    public String getTacGia() { return tacGia; }
    public void setTacGia(String tacGia) {
        if (tacGia == null || tacGia.trim().isEmpty()) throw new IllegalArgumentException("Tac gia khong duoc rong");
        this.tacGia = tacGia.trim();
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) throw new IllegalArgumentException("Nha xuat ban khong duoc rong");
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1450 || namXuatBan > java.time.Year.now().getValue())
            throw new IllegalArgumentException("Nam xuat ban khong hop le");
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia < 0) throw new IllegalArgumentException("Don gia khong duoc am");
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) throw new IllegalArgumentException("So luong khong duoc am");
        this.soLuong = soLuong;
    }

    public String duLieuChung() {
        return maSach + "|" + tenSach + "|" + tacGia + "|" + nhaXuatBan + "|" +
                namXuatBan + "|" + donGia + "|" + soLuong;
    }

    public abstract String getLoaiSach();

    @Override
    public String toString() {
        return "Ma: " + maSach + " | Ten: " + tenSach + " | Tac gia: " + tacGia +
                " | NXB: " + nhaXuatBan + " | Nam: " + namXuatBan +
                " | Don gia: " + String.format("%.0f", donGia) +
                " | So luong: " + soLuong;
    }
}
