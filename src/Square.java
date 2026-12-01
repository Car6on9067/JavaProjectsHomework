public class Square {
    Point point;
    private int lengthSide;


    Square(Point point, int lengthSide){
        if (lengthSide <= 0){
            throw new IllegalArgumentException("Сторона не может быть меньше либо равной нулю");
        }

        this.point = point;
        this.lengthSide = lengthSide;
    }

    Square(int x, int y, int lengthSide){
        this(new Point(x, y), lengthSide);
    }

    public String toString(){
        return "квадрат с точкой в " + point + " со стороной " + lengthSide;

    }

    public void setLengthSide(int side){
        if (side <= 0){
            throw new IllegalArgumentException("Сторона не может быть меньше либо равной нулю");
        }
        lengthSide = side;
    }

    public int getLengthSide(){
        return lengthSide;
    }

    public LomanayaLine getLomanaya(){
        Point a = new Point();
        Point b = new Point();
        Point c = new Point();
        Point d = new Point();
        LomanayaLine lineSquare = new LomanayaLine(new Point(), new Point(), new Point(), new Point());

        lineSquare.points[0].x = point.x;
        lineSquare.points[0].y = point.y;
        lineSquare.points[1].x = point.x + lengthSide;
        lineSquare.points[1].y = point.y;
        lineSquare.points[2].x = point.x;
        lineSquare.points[2].y = point.y - lengthSide;
        lineSquare.points[3].x = point.x - lengthSide;
        lineSquare.points[3].y = point.y;

        return lineSquare;
    }
}