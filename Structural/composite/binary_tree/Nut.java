package Structural.composite.binary_tree;

public abstract class Nut {
    int giaTri;

    public Nut(int giaTri) {
        this.giaTri = giaTri;
    }
    public abstract void duyet();
    public abstract void themTrai(Nut n);
    public abstract void themPhai(Nut n);
    public abstract void xoaTrai(Nut n);
    public abstract void xoaPhai(Nut n);

}
