package Behavioral.ChainofResponsibility.ATM;

public abstract class ChuoiMenhGiaFactory{
    public abstract MenhGiaATM getChuoiMenhGia(int menhGia);
    public void rutTien(int soTien, int menhGiaCaoNhat) {
        MenhGiaATM m = getChuoiMenhGia(menhGiaCaoNhat);
        m.rutTien(soTien);
    }
}
