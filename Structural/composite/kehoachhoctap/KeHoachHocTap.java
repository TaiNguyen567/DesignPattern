package Structural.composite.kehoachhoctap;


public abstract class KeHoachHocTap {
    String ten;
    public KeHoachHocTap(String ten) {

        this.ten = ten;
    }
    public abstract KeHoachHocTap them(KeHoachHocTap kh);

    public abstract void xoa(KeHoachHocTap kh);

    public abstract int getHocPhi();

    public abstract int getSoTC();

    public abstract String toString(String preStr);
}
