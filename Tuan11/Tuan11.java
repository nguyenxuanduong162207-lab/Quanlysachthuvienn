import java.util.ArrayList;
import java.util.Scanner;

public class Tuan11 {

    public interface IThanhtien {
        double thanhTien();
    }

    public static abstract class Sach implements IThanhtien {
        protected String maSach;
        protected String tenSach;
        protected double donGia;
        protected int soLuong;

        public Sach(String maSach, String tenSach, double donGia, int soLuong) {
            this.maSach = maSach;
            this.tenSach = tenSach;
            this.donGia = donGia;
            this.soLuong = soLuong;
        }

        public abstract void xuat();
    }

    public static class SachGiaoKhoa extends Sach {
        private String tinhTrangMoiCu;

        public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, String tinhTrangMoiCu) {
            super(maSach, tenSach, donGia, soLuong);
            this.tinhTrangMoiCu = tinhTrangMoiCu;
        }

        @Override
        public double thanhTien() {
            if (tinhTrangMoiCu != null && "moi".equalsIgnoreCase(tinhTrangMoiCu.trim())) {
                return soLuong * donGia;
            }
            return soLuong * donGia * 0.5;
        }

        @Override
        public void xuat() {
            System.out.printf("[SGK] %s - %s - %s - Thanh tien: %.2f%n",
                    maSach, tenSach, tinhTrangMoiCu, thanhTien());
        }
    }

    public static class SachThamKhao extends Sach {
        private double thue;

        public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
            super(maSach, tenSach, donGia, soLuong);
            this.thue = thue;
        }

        @Override
        public double thanhTien() {
            return soLuong * donGia + thue;
        }

        @Override
        public void xuat() {
            System.out.printf("[STK] %s - %s - Thue: %.2f - Thanh tien: %.2f%n",
                    maSach, tenSach, thue, thanhTien());
        }
    }

    public static class ThuVien {
        private final ArrayList<Sach> ds = new ArrayList<>();

        public void themSach(Sach s) {
            ds.add(s);
        }

        public void themSach(String ma, String ten, double donGia, int soLuong, double thue) {
            ds.add(new SachThamKhao(ma, ten, donGia, soLuong, thue));
        }

        public void themSach(String ma, String ten, double donGia, int soLuong, String tinhTrangMoiCu) {
            ds.add(new SachGiaoKhoa(ma, ten, donGia, soLuong, tinhTrangMoiCu));
        }

        public double tongTien() {
            double tong = 0;
            for (Sach s : ds) {
                s.xuat();
                tong += s.thanhTien();
            }
            return tong;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ThuVien tv = new ThuVien();

        Sach s1 = new SachGiaoKhoa("S01", "Toan", 30000, 5, "cu");
        tv.themSach(s1);
        tv.themSach("S02", "Java", 80000, 4, 10000);
        tv.themSach("S03", "Ly", 40000, 2, "moi");

        System.out.print("Nhap so sach muon them: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.print("Loai (1: SGK, 2: STK): ");
            int loai = Integer.parseInt(sc.nextLine());
            System.out.print("Ma: ");
            String ma = sc.nextLine();
            System.out.print("Ten: ");
            String ten = sc.nextLine();
            System.out.print("Don gia: ");
            double gia = Double.parseDouble(sc.nextLine());
            System.out.print("So luong: ");
            int sl = Integer.parseInt(sc.nextLine());
            if (loai == 1) {
                System.out.print("Tinh trang (moi/cu): ");
                String tt = sc.nextLine();
                tv.themSach(ma, ten, gia, sl, tt);
            } else {
                System.out.print("Thue: ");
                double thue = Double.parseDouble(sc.nextLine());
                tv.themSach(ma, ten, gia, sl, thue);
            }
        }

        System.out.printf("Tong thanh tien: %.2f%n", tv.tongTien());
    }
}