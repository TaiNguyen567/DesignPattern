package Behavioral.ChainofResponsibility.F88;

public abstract class NhanVienF88 {
    String chucVu, ten;
    int hanMucVay;

    public NhanVienF88(String chucVu, String ten, int hanMucVay) {
        this.chucVu = chucVu;
        this.ten = ten;
        this.hanMucVay = hanMucVay;
    }

    public abstract void duyetChovay(int kv);

    public abstract NhanVienF88 capTren(NhanVienF88 capTren);
}
