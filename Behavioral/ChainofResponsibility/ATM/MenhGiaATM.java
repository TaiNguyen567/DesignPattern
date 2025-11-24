package Behavioral.ChainofResponsibility.ATM;

public abstract class MenhGiaATM {
    int menhGia;

    public MenhGiaATM(int menhGia) {
        this.menhGia = menhGia;
    }
    public  abstract MenhGiaATM keTiep(MenhGiaATM n);
    public abstract void rutTien(int soTien);
}
