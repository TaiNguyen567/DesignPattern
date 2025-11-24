package Behavioral.Observer.tigia;

public class MainTiGia {
    public static void main(String[] args) {
        TiGia tiGia = new TiGia();
        NhaDauTu a = new NhaDauTuA(tiGia);
        NhaDauTu b = new NhaDauTuB(tiGia);
        System.out.println("Cả hai");
        tiGia.thaydoiTiGia(5);
        System.out.println("Chỉ có một");
        a.huyDangky();
        tiGia.thaydoiTiGia(-3);
        System.out.println("Đăng ký lại");
        a.dangKy();
        tiGia.thaydoiTiGia(2);
    }
}
