package Behavioral.ChainofResponsibility.tiendien;

public class MainTienDien {
    public static void main(String[] args) {
        TienDienBacThang b1 = new BacThongThuong("1",50,0,1806);
        TienDienBacThang b2 = new BacThongThuong("2",100,50,1866);
        TienDienBacThang b3 = new BacThongThuong("3",200,100,2167);
        TienDienBacThang b4 = new BacThongThuong("4",300,200,2729);
        TienDienBacThang b5 = new BacThongThuong("5",400,300,3050);
        TienDienBacThang b6 = new BacCaoNhat("6",Integer.MAX_VALUE,400,3151);

        b1.keTiep(b2).keTiep(b3).keTiep(b4).keTiep(b5).keTiep(b6);

        System.out.println(b1.tinhTienDien(300));
    }
}
