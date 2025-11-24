package Structural.composite.kehoachhoctap;

public class MonHoc extends KeHoachHocTap {
    int soTC, hocPhi;

    public MonHoc(String ten, int soTC, int hocPhi) {
        super(ten);
        this.soTC = soTC;
        this.hocPhi = hocPhi;
    }

    @Override
    public KeHoachHocTap them(KeHoachHocTap kh) {

        return null;
    }

    @Override
    public void xoa(KeHoachHocTap kh) {

    }

    @Override
    public int getHocPhi() {
        return hocPhi;
    }

    @Override
    public int getSoTC() {
        return soTC;
    }

    @Override
    public String toString(String preStr) {
        return preStr + ten + soTC + hocPhi;
    }
}
