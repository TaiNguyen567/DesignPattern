package Structural.composite.lamlaikhht;

import java.util.ArrayList;
import java.util.List;

public class KHHTChung extends KHHT {
    List<KHHT> khhts = new ArrayList<>();

    public KHHTChung(String ten) {
        super(ten);
    }

    @Override
    public int getsoTC() {
        int i = 0;
        for (var d : khhts) {
            i+=d.getsoTC();
        }
        return i;
    }

    @Override
    public int getHP() {
        int i = 0;
        for (var d : khhts) {
            i+=d.getHP();
        }
        return i;
    }

    @Override
    public KHHT them(KHHT k) {
        khhts.add(k);
        return this;
    }

    @Override
    public void xoa() {

    }

    @Override
    public String getstringTreeFolder(String pre) {
        StringBuilder sb = new StringBuilder();
        sb.append(pre).
                append(ten)
                .append(", Tổng số tín chỉ: ")
                .append(getsoTC())
                .append(", Tổng số học phí: ")
                .append(getHP());
        for (var d : khhts) {
            sb.append("\n").append(d.getstringTreeFolder(pre+ " "));
        }
        return sb.toString();
    }
}
