package baitaplaptrinhhdt;
public class BaiTap1 {
    private static void huongDanSuDung() {
        System.out.println("Cach dung: java BaiTap1 <chieuDai> <chieuRong>");
        System.out.println("  <chieuDai>, <chieuRong>: cac so nguyen duong (vi du: 5 7)");
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            huongDanSuDung();
            return;
        }

        try {
            int chieuDai = Integer.parseInt(args[0]);
            int chieuRong = Integer.parseInt(args[1]);
            HinhChuNhat hcn = new HinhChuNhat(chieuDai, chieuRong);
            System.out.println("Chu vi   : " + hcn.tinhChuVi());
            System.out.println("Dien tich: " + hcn.tinhDienTich());
        } catch (NumberFormatException e) {
            System.out.println("Loi: chieu dai va chieu rong phai la cac so nguyen duong.");
            huongDanSuDung();
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}

class HinhChuNhat {
    private final int chieuDai;
    private final int chieuRong;

    public HinhChuNhat(int chieuDai, int chieuRong) {
        if (chieuDai <= 0 || chieuRong <= 0) {
            throw new IllegalArgumentException("Chieu dai va chieu rong phai la so nguyen duong.");
        }
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public int tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public int tinhDienTich() {
        return chieuDai * chieuRong;
    }
}

