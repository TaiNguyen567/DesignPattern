package Creational.Builder.A5;


import java.util.ArrayList;
import java.util.List;

public class Book {
    private String tuaDe, tacGia;
    private int soTrang;
    List<String> chuongs;

    private Book(Builder b){
        tuaDe = b.tuaDe;
        soTrang = b.soTrang;
        tacGia = b.tacGia;
        chuongs =b.chuongs;
    }

    @Override
    public String toString() {
        return "Cuon sach" +
                "tuaDe='" + tuaDe + '\'' +
                ", tacGia='" + tacGia + '\'' +
                ", soTrang=" + soTrang +
                ", chuongs=" + chuongs +
                '}';
    }

    public static class Builder{
        protected String tuaDe, tacGia;
        protected int soTrang;
        List<String> chuongs = new ArrayList<>();

        public Builder buildTD(String tuaDe){
            this.tuaDe = tuaDe;
            return this;
        }
        public Builder buildTG(String tacGia){
            this.tacGia = tacGia;
            return this;
        }
        public Builder buildST(int soTrang){
            this.soTrang = soTrang;
            return this;
        }
        public Builder buildChuong(String chuong){
            chuongs.add(chuong);
            return this;
        }
        public Book build(){
            return new Book(this);
        }
    }
}
