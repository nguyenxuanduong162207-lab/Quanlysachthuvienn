import java.util.ArrayList;
import java.util.Scanner;

public class Tuan10 {

    public interface IThanhtien {
        void tinhThanhTien();
    }

    public static abstract class Sach implements IThanhtien {
        protected String maSach;
        protected String ngayNhap;
        protected double donGia;
        protected int soLuong;
        protected String nhaXuatBan;
        protected double thanhTien;

        public Sach() {
        }

        public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
            this.maSach = maSach;
            this.ngayNhap = ngayNhap;
            this.donGia = donGia;
            this.soLuong = soLuong;
            this.nhaXuatBan = nhaXuatBan;
        }

        public String getMaSach() {
            return maSach;
        }

        public double getThanhTien() {
            return thanhTien;
        }

        public void setDonGia(double donGia) {
            this.donGia = donGia;
            tinhThanhTien();
        }

        public void setSoLuong(int soLuong) {
            this.soLuong = soLuong;
            tinhThanhTien();
        }

        public void nhap(Scanner sc) {
            System.out.print("Ma sach: ");
            maSach = sc.nextLine();
            System.out.print("Ngay nhap: ");
            ngayNhap = sc.nextLine();
            System.out.print("Don gia: ");
            donGia = Double.parseDouble(sc.nextLine());
            System.out.print("So luong: ");
            soLuong = Integer.parseInt(sc.nextLine());
            System.out.print("Nha xuat ban: ");
            nhaXuatBan = sc.nextLine();
        }

        public void xuat() {
            System.out.printf("Ma: %s | Ngay: %s | Don gia: %.2f | SL: %d | NXB: %s | Thanh tien: %.2f%n",
                    maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thanhTien);
        }
    }

    public static class SachGiaoKhoa extends Sach {
        private String tinhTrang;

        public SachGiaoKhoa() {
        }

        public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
            super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
            this.tinhTrang = tinhTrang;
            tinhThanhTien();
        }

        @Override
        public void nhap(Scanner sc) {
            super.nhap(sc);
            System.out.print("Tinh trang (moi/cu): ");
            tinhTrang = sc.nextLine();
            tinhThanhTien();
        }

        @Override
        public void tinhThanhTien() {
            if (tinhTrang != null && "moi".equalsIgnoreCase(tinhTrang.trim())) {
                thanhTien = soLuong * donGia;
            } else {
                thanhTien = soLuong * donGia * 0.5;
            }
        }
    }

    public static class SachThamKhao extends Sach {
        private double thue;

        public SachThamKhao() {
        }
        public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
            super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
            this.thue = thue;
            tinhThanhTien();
        }

        @Override
        public void nhap(Scanner sc) {
            super.nhap(sc);
            System.out.print("Thue: ");
            thue = Double.parseDouble(sc.nextLine());
            tinhThanhTien();
        }

        @Override
        public void tinhThanhTien() {
            thanhTien = soLuong * donGia + thue;
        }
    }

    public static class DSSach {
        private final ArrayList<Sach> ds = new ArrayList<>();

        public void themMoi(Sach s) {
            ds.add(s);
        }

        public boolean xoa(String maSach) {
            return ds.removeIf(s -> s.getMaSach().equalsIgnoreCase(maSach));
        }

        public boolean capNhat(String maSach, double donGiaMoi, int soLuongMoi) {
            for (Sach s : ds) {
                if (s.getMaSach().equalsIgnoreCase(maSach)) {
                    s.setDonGia(donGiaMoi);
                    s.setSoLuong(soLuongMoi);
                    return true;
                }
            }
            return false;
        }

        public void thongKe() {
            int demSGK = 0, demSTK = 0;
            double tienSGK = 0, tienSTK = 0;
            for (Sach s : ds) {
                if (s instanceof SachGiaoKhoa) {
                    demSGK++;
                    tienSGK += s.getThanhTien();
                } else if (s instanceof SachThamKhao) {
                    demSTK++;
                    tienSTK += s.getThanhTien();
                }
            }
            System.out.printf("SGK: %d cuon, tong tien: %.2f%n", demSGK, tienSGK);
            System.out.printf("STK: %d cuon, tong tien: %.2f%n", demSTK, tienSTK);
        }

        public void xuatTatCa() {
            for (Sach s : ds) {
                s.xuat();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        SachGiaoKhoa sgk = new SachGiaoKhoa();
        sgk.nhap(sc);
        ds.themMoi(sgk);

        SachThamKhao stk = new SachThamKhao();
        stk.nhap(sc);
        ds.themMoi(stk);

        ds.xuatTatCa();
        ds.thongKe();

        ds.capNhat(sgk.getMaSach(), 50000, 3);
        ds.xoa(stk.getMaSach());
        ds.thongKe();
    }
}