package Structural.composite.lamlaikhht;

public class mainkhht {
    public static void main(String[] args) {
        KHHT nam = new KHHTChung("Năm học 2025-2026");
        KHHT ky = new KHHTChung("Kỳ 1");
        KHHT android = new MH("Di động",3,10000000);
        KHHT ds = new MH("Design Patterns",3,10000000);
        nam.them(ky);
        ky.them(android).them(ds);
        System.out.println(nam.getstringTreeFolder(" "));
    }
}
