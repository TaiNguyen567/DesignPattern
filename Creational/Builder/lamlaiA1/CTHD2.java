package Creational.Builder.lamlaiA1;

public class CTHD2 {
    String sl, sp, dg;
    float ck;

    public CTHD2(String sp, String sl, String dg, float ck) {
        this.sp = sp;
        this.sl = sl;
        this.dg = dg;
        this.ck = ck;
    }

    @Override
    public String toString() {
        return "CTHD2{" +
                "sp='" + sp + '\'' +
                ", sl='" + sl + '\'' +
                ", dg='" + dg + '\'' +
                ", ck=" + ck +
                '}';
    }

    public String getSl() {
        return sl;
    }

    public void setSl(String sl) {
        this.sl = sl;
    }

    public String getSp() {
        return sp;
    }

    public void setSp(String sp) {
        this.sp = sp;
    }

    public String getDg() {
        return dg;
    }

    public void setDg(String dg) {
        this.dg = dg;
    }

    public float getCk() {
        return ck;
    }

    public void setCk(float ck) {
        this.ck = ck;
    }
}
