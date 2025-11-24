package Behavioral.Template.MySinhVien;

public class MainSV {
    public static void main(String[] args) {
        MySinhVienDB ls = new MySinhVienDB();
        MySinhVien sv = new MySinhVien(123,"Nguyen Van A","08/05/1952","Khanh Hoa");
        MySinhVien sv1 = new MySinhVien(153,"Nguyen Van B","08/05/1952","Khanh Hoa");
        MySinhVien sv2 = new MySinhVien(173,"Nguyen Van C","08/05/1952","Khanh Hoa");
        ls.add(sv);
        ls.add(sv1);
        ls.add(sv2);
        System.out.println(ls.getID(sv));
        System.out.println(ls.toString());
        System.out.println(ls.findByID(123));
        ls.update(sv1);
        ls.deleteByID(123);
        System.out.println(ls.toString());
    }
}
