package Structural.Decorator.B1;

public class Bieuthucdongian extends Bieuthuc {
    float toanHang;

    public Bieuthucdongian(float toanHang) {
        this.toanHang = toanHang;
    }

    @Override
    public float giaTri() {
        return toanHang;
    }

    @Override
    public String bieuthuc() {
        return String.valueOf(toanHang);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
