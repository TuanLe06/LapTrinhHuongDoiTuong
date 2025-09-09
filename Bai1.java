class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public void hienThiThongTin() {
        System.out.println("Hinh chu nhat: " +
                "Dai = " + chieuDai +
                ", Rong = " + chieuRong +
                ", Chu vi = " + tinhChuVi() +
                ", Dien tich = " + tinhDienTich());
    }
}

public class Bai1 {
    public static void main(String[] args) {
        HinhChuNhat h1 = new HinhChuNhat(4, 3);
        HinhChuNhat h2 = new HinhChuNhat(6, 2);

        h1.hienThiThongTin();
        h2.hienThiThongTin();
    }
}
