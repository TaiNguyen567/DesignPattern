package Structural.composite.file2;

public class Mainfile {
    public static void main(String[] args) {
        abstractFile odia = new folder("D: ","20/6/2005");
        abstractFile data = new folder("tenhienthi","5/6/2005");
        abstractFile monhoc = new file("thietke","5/6/2005");
        odia.addItem2(data);
        data.addItem2(monhoc);
        System.out.println(monhoc.getPath());
        System.out.println(monhoc.getstringTreeFolder(" "));
    }
}
