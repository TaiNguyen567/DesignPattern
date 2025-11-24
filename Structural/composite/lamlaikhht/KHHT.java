package Structural.composite.lamlaikhht;

public abstract class KHHT {
    String ten;

    public KHHT(String ten) {
        this.ten = ten;
    }

    public abstract int getsoTC();

    public abstract int getHP();

    public abstract KHHT them(KHHT k);

    public abstract void xoa();

    public abstract String getstringTreeFolder(String pre);
}
