package Structural.Decorator.B1;

public class Cong extends Bieuthucdecorator{
    float toanHang;

    public Cong(Bieuthuc bt, float toanHang) {
        super(bt);
        this.toanHang = toanHang;
    }

    @Override
    public float giaTri() {
        return super.giaTri()+toanHang;
    }

    @Override
    public String bieuthuc() {
        return super.bieuthuc()+"+"+toanHang;
    }
}
