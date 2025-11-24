package Creational.Builder.lamlaiA1;


public class MainHD {
    public static void main(String[] args) {
        HoaDon2 hoaDon = new HoaDon2.Builder().builderHeader("4234", "5/9", "Tài")
                .addCTHD2("Iphone", "34234234", "6", 0.55f)
                .addCTHD2("Tablet","34234234" , "7", 0.55f)
                .build();
        System.out.println(hoaDon.toString());
    }
}