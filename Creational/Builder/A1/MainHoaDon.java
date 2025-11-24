package Creational.Builder.A1;

public class MainHoaDon {
    public static void main(String[] args){
        HoaDon hoaDon = new HoaDon.Builder()
                .builderHeader("001", "29/9/25", "Thành Tài")
                .addCTHD("Vàng 9999",125_000,1, 0.05f)
                .addCTHD("Iphone 21",12_000,1, 0.08f)
                .addCTHD("Rolex",100_000,1, 0.02f)
                .build();
        System.out.println(hoaDon.toString());
    }
}