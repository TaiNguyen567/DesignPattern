package Creational.Factory.lamlaishape;

public class shape {
    private String brush;
    private String paper;
    private String frame;

    public shape(String brush, String paper, String frame) {
        this.brush = brush;
        this.paper = paper;
        this.frame = frame;
    }

    @Override
    public String toString() {
        return "shape{" +
                "brush='" + brush + '\'' +
                ", paper='" + paper + '\'' +
                ", frame='" + frame + '\'' +
                '}';
    }

    public String draw(){
        return toString();
    }
}
