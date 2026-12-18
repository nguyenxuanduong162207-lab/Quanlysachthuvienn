import java.util.ArrayList;
import java.util.Scanner;

public class Tuan9 {

    public static class Sach {
        protected String maSach;
        protected String ngayNhap;
        protected double donGia;
        protected int soLuong;
        protected String nhaXuatBan;

        public Sach() {
        }

        public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
            this.maSach = maSach;
            this.ngayNhap = ngayNhap;
            this.donGia = donGia;
            this.soLuong = soLuong;
            this.nhaXuatBan = nhaXuatBan;
        }

        public double getDonGia() {
            return donGia;
        }

        public String getNhaXuatBan() {
            return nhaXuatBan;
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

        public double thanhTien() {
            return soLuong * donGia;
        }

        public void xuat() {
            System.out.printf("Ma: %s | Ngay: %s | Don gia: %.2f | SL: %d | NXB: %s",
                    maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        }
    }

    public static class SachGiaoKhoa extends Sach {
        private String tinhTrang;

        public SachGiaoKhoa() {
        }

        public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
            super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
            this.tinhTrang = tinhTrang;
        }

        @Override
        public void nhap(Scanner sc) {
            super.nhap(sc);
            System.out.print("Tinh trang (moi/cu): ");
            tinhTrang = sc.nextLine();
        }

        @Override
        public double thanhTien() {
            if (tinhTrang != null && "moi".equalsIgnoreCase(tinhTrang.trim())) {
                return soLuong * donGia;
            }
            return soLuong * donGia * 0.5;
        }

        @Override
        public void xuat() {
            super.xuat();
            System.out.printf(" | Tinh trang: %s | Thanh tien: %.2f%n", tinhTrang, thanhTien());
        }
    }

    public static class SachThamKhao extends Sach {
        private double thue;

        public SachThamKhao() {
        }

        public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
            super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
            this.thue = thue;
        }

        @Override
        public void nhap(Scanner sc) {
            super.nhap(sc);
            System.out.print("Thue: ");
            thue = Double.parseDouble(sc.nextLine());
        }

        @Override
        public double thanhTien() {
            return soLuong * donGia + thue;
        }

        @Override
        public void xuat() {
            super.xuat();
            System.out.printf(" | Thue: %.2f | Thanh tien: %.2f%n", thue, thanhTien());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> ds = new ArrayList<>();

        System.out.print("Nhap so luong sach: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.print("Loai (1: SGK, 2: STK): ");
            int loai = Integer.parseInt(sc.nextLine());
            Sach s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
            s.nhap(sc);
            ds.add(s);
        }

        double tongSGK = 0;
        double tongSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        for (Sach s : ds) {
            s.xuat();
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.thanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.thanhTien();
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }

        System.out.printf("Tong tien SGK: %.2f%n", tongSGK);
        System.out.printf("Tong tien STK: %.2f%n", tongSTK);
        double tbSTK = (demSTK == 0) ? 0 : tongDonGiaSTK / demSTK;
        System.out.printf("Trung binh cong don gia STK: %.2f%n", tbSTK);

        System.out.print("Nhap NXB X can loc SGK: ");
        String nxbX = sc.nextLine();
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                s.xuat();
            }
        }
    }
}