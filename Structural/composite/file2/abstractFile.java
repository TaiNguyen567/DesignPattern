package Structural.composite.file2;

public abstract class abstractFile {
    String ten, ngayTao;
    String path;
    String preStr = " ";

    public abstractFile(String ten, String ngayTao) {
        this.ten = ten;
        this.ngayTao = ngayTao;
        this.path = ten;
    }
    public abstract String getstringTreeFolder(String preStr);

    public String getPath(){
        return path;
    }

    public abstract void addItem2(abstractFile f);
    public abstract void removeItem2(abstractFile f);
}
