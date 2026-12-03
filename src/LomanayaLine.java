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

    public double getLength() {
        double length = 0;
        for (int i = 0; i < points.length - 1; i++){
            length += getDistance(points[i], points[i+1]);
        }
        return length;
    }

    public double getDistance(Point p1, Point p2){
        return Math.hypot(p2.x - p1.x, p2.y - p1.y);
    }
    @Override
    public String toString() {
        return "ломаная линия проходящая через точки: " + Arrays.toString(points);
    }
}
