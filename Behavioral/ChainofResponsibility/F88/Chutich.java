package Behavioral.ChainofResponsibility.F88;

public class Chutich extends NhanVienF88 {
    public Chutich(String chucVu, String ten, int hanMucVay) {
        super(chucVu, ten, hanMucVay);
    }

    @Override
    public void duyetChovay(int kv) {
        if(kv <= hanMucVay){
            System.out.println(chucVu + " " + ten + "duyet khoan vay" + kv);
        }
        else {
            System.out.println("Ra ngan hang vay");
        }
    }

    @Override
    public NhanVienF88 capTren(NhanVienF88 capTren) {
        return null;
    }
}
