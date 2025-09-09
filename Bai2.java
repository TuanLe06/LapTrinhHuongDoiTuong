class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;

    private static int tongSV = 0;

    public SinhVien(String maSV, String hoTen, int tuoi) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        tongSV++;
    }

    public void hienThiThongTin() {
        System.out.println("Ma SV: " + maSV + ", Ho ten: " + hoTen + ", Tuoi: " + tuoi);
    }

    public static int getTongSV() {
        return tongSV;
    }
}

public class Bai2 {
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien("SV001", "Nguyen Van A", 20);
        SinhVien sv2 = new SinhVien("SV002", "Tran Thi B", 21);
        SinhVien sv3 = new SinhVien("SV003", "Le Van C", 22);

        sv1.hienThiThongTin();
        sv2.hienThiThongTin();
        sv3.hienThiThongTin();

        System.out.println("Tong so sinh vien da tao: " + SinhVien.getTongSV());
    }
}
