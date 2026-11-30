import java.util.Arrays;

public class LomanayaLine {
    Point[] points;

    LomanayaLine(Point... points){
        this.points = points;
    }

    LomanayaLine(){
        this(null);
    }

    public void addNewPoints(Point... points){
        if (points != null && points.length != 0){
            int counter;
            Point[] newPoints = points;
            Point[] tempArr = new Point[newPoints.length + this.points.length];

            for (counter = 0; counter < this.points.length; counter++){
                tempArr[counter] = this.points[counter];
            }

            for (counter = 0; counter < newPoints.length; counter++){
                tempArr[this.points.length+counter] =  newPoints[counter];
            }
            this.points = tempArr;
        }
    }

    @Override
    public String toString() {
        return "ломаная линия проходящая через точки: " + Arrays.toString(points);
    }
}
