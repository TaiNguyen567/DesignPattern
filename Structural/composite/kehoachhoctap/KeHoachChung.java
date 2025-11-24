package Structural.composite.kehoachhoctap;

import java.util.ArrayList;
import java.util.List;

public class KeHoachChung extends KeHoachHocTap{
    List<KeHoachHocTap> khhts = new ArrayList<>();

    public KeHoachChung(String ten){
        super(ten);
    }

    @Override
    public KeHoachHocTap them(KeHoachHocTap kh) {
        khhts.add(kh);
        return this;
    }

    @Override
    public void xoa(KeHoachHocTap kh) {
        if(khhts.contains(kh)){
            khhts.remove(kh);
        }
    }

    @Override
    public int getHocPhi() {
        int t = 0;
        for(var kh : khhts){
            t += kh.getHocPhi();
        }
        return t;
    }

    @Override
    public int getSoTC() {
        int tc = 0;
        for(var kh : khhts){
            tc += kh.getSoTC();
        }
        return tc;
    }

    @Override
    public String toString(String preStr) {
        StringBuilder builder = new StringBuilder();
        builder.append(preStr).append("\n");
        for(var k : khhts){
            builder.append("\n").append(k.toString(" "));
        }
        return builder.toString();
    }
}
