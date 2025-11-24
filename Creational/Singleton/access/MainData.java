package Creational.Singleton.access;

public class MainData {
    public static void main (String[] args){
        DataAccess ui1 = DataAccess.getInstance();
        DataAccess ui2 = DataAccess.getInstance();
        ui1.add(new SanPham("kera","Keo kera",153500));
        ui1.add(new SanPham("st1","banh oishi",55500));
        ui2.add(new SanPham("st3","Keo oi",558500));
        ui1.add(new SanPham("st4","banh u",7512500));
        System.out.println("-------------D1--------------");
        ui1.display();
        System.out.println("-------------D2--------------");
        ui2.display();
    }
}
