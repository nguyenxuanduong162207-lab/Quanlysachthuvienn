import java.io.IOException;
import java.util.Scanner;

public class Main_Duong {
    private static final Scanner sc = new Scanner(System.in);
    private static final DSSach_Duong ds = new DSSach_Duong();
    private static final String FILE = "SACH.TXT";

    private static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine().trim();
    }

    private static int nhapInt(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen.");
            }
        }
    }

    private static double nhapDouble(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so.");
            }
        }
    }

    private static Sach_Duong nhapSach() {
        String ma = nhapChuoi("Ma sach: ");
        String ten = nhapChuoi("Ten sach: ");
        String tg = nhapChuoi("Tac gia: ");
        String nxb = nhapChuoi("Nha xuat ban: ");
        int nam = nhapInt("Nam xuat ban: ");
        double gia = nhapDouble("Don gia: ");
        int sl = nhapInt("So luong: ");
        int loai = nhapInt("Loai sach (1-SGK, 2-STK): ");
        if (loai == 1) {
            String tt = nhapChuoi("Tinh trang (Moi/Cu): ");
            return new SachGiaoKhoa_Duong(ma,ten,tg,nxb,nam,gia,sl,tt);
        }
        if (loai == 2) {
            double thue = nhapDouble("Thue (%): ");
            return new SachThamKhao_Duong(ma,ten,tg,nxb,nam,gia,sl,thue);
        }
        throw new IllegalArgumentException("Loai sach khong hop le");
    }

    public static void main(String[] args) {
        try {
            ds.docFile(FILE);
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }

        int chon;
        do {
            System.out.println("\n===== QUAN LY THU VIEN =====");
            System.out.println("1. Them sach");
            System.out.println("2. Sua sach");
            System.out.println("3. Xoa sach");
            System.out.println("4. Tim kiem sach");
            System.out.println("5. Hien thi danh sach");
            System.out.println("6. Thong ke");
            System.out.println("7. Xuat SGK theo nha xuat ban");
            System.out.println("8. Ghi file");
            System.out.println("9. Doc file");
            System.out.println("0. Thoat");
            chon = nhapInt("Chon: ");
            try {
                switch (chon) {
                    case 1:
                        ds.them(nhapSach());
                        System.out.println("Them sach thanh cong.");
                        break;
                    case 2:
                        String maSua = nhapChuoi("Nhap ma sach can sua: ");
                        ds.sua(maSua, nhapChuoi("Ten moi: "), nhapChuoi("Tac gia moi: "),
                                nhapChuoi("NXB moi: "), nhapInt("Nam XB moi: "),
                                nhapDouble("Don gia moi: "), nhapInt("So luong moi: "));
                        System.out.println("Cap nhat thanh cong.");
                        break;
                    case 3:
                        ds.xoa(nhapChuoi("Ma sach can xoa: "));
                        System.out.println("Xoa thanh cong.");
                        break;
                    case 4:
                        System.out.println(ds.tim(nhapChuoi("Ma sach can tim: ")));
                        break;
                    case 5: ds.hienThi(); break;
                    case 6: ds.thongKe(); break;
                    case 7: ds.xuatTheoNXB(nhapChuoi("Nhap ten NXB: ")); break;
                    case 8:
                        ds.ghiFile(FILE);
                        System.out.println("Da ghi du lieu vao " + FILE);
                        break;
                    case 9:
                        ds.docFile(FILE);
                        System.out.println("Da doc du lieu tu " + FILE);
                        break;
                    case 0:
                        ds.ghiFile(FILE);
                        System.out.println("Da luu du lieu. Tam biet!");
                        break;
                    default: System.out.println("Lua chon khong hop le.");
                }
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (chon != 0);
    }
}
