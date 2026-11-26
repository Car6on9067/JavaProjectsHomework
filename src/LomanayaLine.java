import java.util.Arrays;

public class LomanayaLine {
    Point[] points;

    LomanayaLine(Point... points){
        this.points = points;
    }

    LomanayaLine(){
        this(null);
    }

    @Override
    public String toString() {
        return "ломаная линия проходящая через точки: " + Arrays.toString(points);
    }
}
