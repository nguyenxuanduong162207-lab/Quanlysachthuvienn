import java.io.*;
import java.util.ArrayList;

public class DSSach_Duong {
    private final ArrayList<Sach_Duong> danhSach = new ArrayList<>();

    public ArrayList<Sach_Duong> getDanhSach() { return danhSach; }

    public void them(Sach_Duong sach) throws Exception {
        if (timViTri(sach.getMaSach()) != -1) throw new Exception("Ma sach da ton tai");
        danhSach.add(sach);
    }

    private int timViTri(String ma) {
        for (int i = 0; i < danhSach.size(); i++)
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(ma)) return i;
        return -1;
    }

    public Sach_Duong tim(String ma) throws Exception {
        int viTri = timViTri(ma);
        if (viTri == -1) throw new Exception("Khong tim thay sach co ma " + ma);
        return danhSach.get(viTri);
    }

    public void xoa(String ma) throws Exception {
        danhSach.remove(tim(ma));
    }

    public void hienThi() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach_Duong s : danhSach) System.out.println(s);
    }

    public void sua(String ma, String ten, String tacGia, String nxb,
                    int nam, double gia, int soLuong) throws Exception {
        Sach_Duong s = tim(ma);
        s.setTenSach(ten);
        s.setTacGia(tacGia);
        s.setNhaXuatBan(nxb);
        s.setNamXuatBan(nam);
        s.setDonGia(gia);
        s.setSoLuong(soLuong);
    }

    public void thongKe() {
        double sgk = 0, stk = 0, tong = 0, tongGiaThamKhao = 0;
        int demThamKhao = 0;
        for (Sach_Duong s : danhSach) {
            tong += s.tinhThanhTien();
            if (s instanceof SachGiaoKhoa_Duong) sgk += s.tinhThanhTien();
            if (s instanceof SachThamKhao_Duong) {
                stk += s.tinhThanhTien();
                tongGiaThamKhao += s.getDonGia();
                demThamKhao++;
            }
        }
        System.out.printf("Tong tien SGK: %.0f%n", sgk);
        System.out.printf("Tong tien sach tham khao: %.0f%n", stk);
        System.out.printf("Tong tien tat ca sach: %.0f%n", tong);
        if (demThamKhao > 0)
            System.out.printf("Trung binh don gia sach tham khao: %.0f%n", tongGiaThamKhao / demThamKhao);
        else System.out.println("Chua co sach tham khao.");
    }

    public void xuatTheoNXB(String nxb) {
        boolean found = false;
        for (Sach_Duong s : danhSach) {
            if (s instanceof SachGiaoKhoa_Duong && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("Khong co sach giao khoa cua NXB nay.");
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach_Duong s : danhSach) {
                String loai = s.getLoaiSach();
                bw.write(loai + "|" + s.duLieuChung() + "|");
                if (s instanceof SachGiaoKhoa_Duong)
                    bw.write(((SachGiaoKhoa_Duong) s).getTinhTrang());
                else
                    bw.write(String.valueOf(((SachThamKhao_Duong) s).getThue()));
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        danhSach.clear();
        File file = new File(tenFile);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int soDong = 0;
            while ((line = br.readLine()) != null) {
                soDong++;
                try {
                    String[] a = line.split("\\|", -1);
                    if (a.length != 9) throw new IllegalArgumentException("Sai dinh dang");
                    String ma=a[1], ten=a[2], tg=a[3], nxb=a[4];
                    int nam=Integer.parseInt(a[5]);
                    double gia=Double.parseDouble(a[6]);
                    int sl=Integer.parseInt(a[7]);
                    Sach_Duong s;
                    if (a[0].equals("SGK"))
                        s = new SachGiaoKhoa_Duong(ma,ten,tg,nxb,nam,gia,sl,a[8]);
                    else if (a[0].equals("STK"))
                        s = new SachThamKhao_Duong(ma,ten,tg,nxb,nam,gia,sl,Double.parseDouble(a[8]));
                    else throw new IllegalArgumentException("Loai sach khong hop le");
                    them(s);
                } catch (Exception e) {
                    System.out.println("Bo qua dong " + soDong + ": " + e.getMessage());
                }
            }
        }
    }
}
