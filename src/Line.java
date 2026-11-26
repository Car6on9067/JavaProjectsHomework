import java.util.Arrays;

public class Line {                  //ЛОМАНАЯ ЛИНИЯ
    Point[] points;

    public Line() {

    }

    public Line(Point... points) {
        this.points = points;
    }

    public String toString(){
        String result = "Линия ";
        return result + Arrays.toString(points );
    }

    public void shiftLine(int x, int y){

        Point shiftPoint = points[0];
        shiftPoint.x+=x;
        shiftPoint.y+=y;

    }

}
