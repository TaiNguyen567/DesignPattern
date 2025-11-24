package Structural.Decorator.B1;

public class Tru extends Bieuthucdecorator {
    float toanHang;

    public Tru(Bieuthuc bt, float toanHang) {
        super(bt);
        this.toanHang = toanHang;
    }

    @Override
    public float giaTri() {
        return super.giaTri()+toanHang;
    }

    @Override
    public String bieuthuc() {
        return super.bieuthuc()+"-"+toanHang;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
