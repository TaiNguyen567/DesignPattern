package Behavioral.ChainofResponsibility.tiendien;

public class BacCaoNhat extends  TienDienBacThang{
    public BacCaoNhat(String tenBac, int max, int min, int gia) {
        super(tenBac, max, min, gia);
    }

    @Override
    public TienDienBacThang keTiep(TienDienBacThang k) {
        return null;
    }

    @Override
    public int tinhTienDien(int soKW) {
        return (soKW - min)*gia;
    }
}
