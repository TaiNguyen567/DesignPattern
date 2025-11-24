package Behavioral.ChainofResponsibility.tiendien;

public abstract class TienDienBacThang {

    String tenBac;
    int max, min, gia;

    public TienDienBacThang(String tenBac, int max, int min, int gia) {
        this.tenBac = tenBac;
        this.max = max;
        this.min = min;
        this.gia = gia;
    }

    public abstract TienDienBacThang keTiep(TienDienBacThang k);
    public abstract int tinhTienDien(int soKW);
}
