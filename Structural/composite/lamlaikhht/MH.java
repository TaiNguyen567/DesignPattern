package Structural.composite.lamlaikhht;

public class MH extends KHHT {
    int soTC = 0, hocPhi = 0;

    public MH(String ten, int soTC, int hocPhi) {
        super(ten);
        this.soTC = soTC;
        this.hocPhi = hocPhi;
    }

    @Override
    public int getsoTC() {
        return soTC;
    }

    @Override
    public int getHP() {
        return hocPhi;
    }

    @Override
    public KHHT them(KHHT k) {
        return k;
    }

    @Override
    public void xoa() {

    }

    @Override
    public String getstringTreeFolder(String pre) {
        return ten + " Số tín chỉ: " + soTC + " Số học phí: " + hocPhi;
    }
}
