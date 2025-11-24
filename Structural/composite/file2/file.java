package Structural.composite.file2;

public class file extends abstractFile {
    public file(String ten, String ngayTao) {
        super(ten, ngayTao);
    }



    @Override
    public String getstringTreeFolder(String preStr) {
        return preStr + ten;
    }

    @Override
    public String getPath() {
        return super.getPath();
    }

    @Override
    public void addItem2(abstractFile f) {

    }

    @Override
    public void removeItem2(abstractFile f) {

    }
}
