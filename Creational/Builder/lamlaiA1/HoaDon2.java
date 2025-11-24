package Creational.Builder.lamlaiA1;

import java.util.ArrayList;
import java.util.List;

public class HoaDon2 {
    Header2 header;
    List<CTHD2> cthd2s;

    private HoaDon2(Builder b) {
        this.header = b.header;
        this.cthd2s = b.cthd2s;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(header.toString());
        for (var cthd2 : cthd2s) {
            builder.append("\n").append(cthd2.toString());
        }
        return builder.toString();
    }
    public static class Builder{
        Header2 header;
        List<CTHD2> cthd2s = new ArrayList<>();
        public Builder builderHeader(String maHD, String ngayBan, String tenKH) {
            header = new Header2(maHD, ngayBan, tenKH);
            return this;
        }
        public Builder addCTHD2(String sp, String sl, String dg, float ck){
            cthd2s.add(new CTHD2(sp,sl,dg,ck));
            return this;
        }
        public HoaDon2 build(){
            return new HoaDon2(this);
        }
    }
}
