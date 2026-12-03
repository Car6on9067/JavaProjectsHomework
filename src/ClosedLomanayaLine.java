public class ClosedLomanayaLine extends LomanayaLine{ //ЗАМКНУТАЯ ЛОМАНАЯ ЛИНИЯ 2.1.2

    public ClosedLomanayaLine(Point... points){
        super(points);
    }

    public ClosedLomanayaLine(){
        super();
    }

    @Override
    public double getLength(){
        if (points == null || points.length < 2){
            return 0;
        }
        double length = super.getLength();
        length += getDistance(points[points.length-1], points[0]);
        return length;
    }


}
