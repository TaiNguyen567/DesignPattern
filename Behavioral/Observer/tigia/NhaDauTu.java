package Behavioral.Observer.tigia;

public abstract class NhaDauTu implements TiGia.TiGiaListener{
    TiGia tigia;

    public NhaDauTu(TiGia tiGia) {
        this.tigia = tiGia;
        tigia.attach(this);
    }

//    2 phương thức phát sinh để demo
    public void dangKy(){
        tigia.attach(this);
    }
    public void huyDangky(){
        tigia.detach(this);
    }
}
