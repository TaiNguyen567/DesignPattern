package Behavioral.ChainofResponsibility.F88;

public class NhanvienchovayF88 extends NhanVienF88{
    NhanVienF88 capTren;

    public NhanvienchovayF88(String chucVu, String ten, int hanMucVay, NhanVienF88 capTren) {
        super(chucVu, ten, hanMucVay);
        this.capTren = capTren;
    }

    @Override
    public void duyetChovay(int kv) {
        if(kv <= hanMucVay){
            System.out.println(chucVu + " " + ten + "Duyet khoan vay" + kv);
        }
        else {
            this.capTren.duyetChovay(kv);
        }
    }

    @Override
    public NhanVienF88 capTren(NhanVienF88 capTren) {
        this.capTren = capTren;
        return capTren;
    }
}
