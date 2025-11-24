package Structural.Decorator.B1;

public class Nhan extends Bieuthucdecorator{
    float toanHang;

    public Nhan(Bieuthuc bt, float toanHang) {
        super(bt);
        this.toanHang = toanHang;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public float giaTri() {
        return super.giaTri()+toanHang;
    }

    @Override
    public String bieuthuc() {
        return super.bieuthuc()+"*"+toanHang;
    }
}
