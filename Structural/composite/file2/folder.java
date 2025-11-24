package Structural.composite.file2;

import java.util.ArrayList;
import java.util.List;

public class folder extends abstractFile {
    List<abstractFile> list = new ArrayList<>();

    public folder(String ten, String ngayTao) {
        super(ten, ngayTao);
    }


    @Override
    public String getstringTreeFolder(String preStr) {
        StringBuilder b = new StringBuilder();
        b.append(preStr).append(this.ten);
        for(var file : list){
            b.append("\n").append(file.getstringTreeFolder("  "));
        }
        return b.toString();
    }

    @Override
    public String getPath() {
        return super.getPath();
    }

    @Override
    public void addItem2(abstractFile f) {
        f.path = this.path + "\\" + f.path;
        list.add(f);
    }

    @Override
    public void removeItem2(abstractFile f) {
        if(list.contains(f)){
            list.remove(f);
        }
    }
}
