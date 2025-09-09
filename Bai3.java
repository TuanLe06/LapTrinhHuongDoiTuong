import java.util.*;

class TaiKhoan {
    private String soTK;
    private String chuTK;
    private double soDu;

    private static double laiSuat = 0.05; // 5%

    public TaiKhoan(String soTK, String chuTK, double soDu) {
        this.soTK = soTK;
        this.chuTK = chuTK;
        this.soDu = soDu;
    }

    public void napTien(double soTien) {
        soDu += soTien;
        System.out.println("Nap " + soTien + " vao tai khoan " + soTK);
    }

    public void rutTien(double soTien) {
        if (soTien <= soDu) {
            soDu -= soTien;
            System.out.println("Rut " + soTien + " tu tai khoan " + soTK);
        } else {
            System.out.println("So du khong du!");
        }
    }

    public void tinhLai() {
        double tienLai = soDu * laiSuat;
        soDu += tienLai;
    }

    public void hienThiThongTin() {
        System.out.println("So TK: " + soTK + ", Chu TK: " + chuTK + ", So du: " + soDu);
    }

    public static void thayDoiLaiSuat(double lai) {
        laiSuat = lai;
    }

    public String getSoTK() {
        return soTK;
    }

    public double getSoDu() {
        return soDu;
    }
}

public class Bai3 {
    public static void main(String[] args) {
        ArrayList<TaiKhoan> ds = new ArrayList<>();

        TaiKhoan tk1 = new TaiKhoan("001", "Nguyen Van A", 1000);
        TaiKhoan tk2 = new TaiKhoan("002", "Tran Thi B", 2000);

        ds.add(tk1);
        ds.add(tk2);

        tk1.napTien(500);
        tk2.rutTien(300);

        for (TaiKhoan tk : ds) {
            tk.tinhLai();
            tk.hienThiThongTin();
        }

        ds.sort((a, b) -> Double.compare(b.getSoDu(), a.getSoDu()));

        System.out.println("Danh sach sau khi sap xep:");
        for (TaiKhoan tk : ds) {
            tk.hienThiThongTin();
        }
    }
}
