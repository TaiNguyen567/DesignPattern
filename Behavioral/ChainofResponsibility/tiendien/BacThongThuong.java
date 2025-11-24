package Behavioral.ChainofResponsibility.tiendien;

public class BacThongThuong extends TienDienBacThang{
    public BacThongThuong(String tenBac, int max, int min, int gia) {
        super(tenBac, max, min, gia);
        this.keTiep = keTiep;
    }

    TienDienBacThang keTiep;
    @Override
    public TienDienBacThang keTiep(TienDienBacThang k) {
        this.keTiep = k;
        return keTiep;
    }

    @Override
    public int tinhTienDien(int soKW) {
        if (soKW <= max)
            return (soKW - min)*gia;
        else
            return (max - min)*gia + keTiep.tinhTienDien(soKW);
    }
}
