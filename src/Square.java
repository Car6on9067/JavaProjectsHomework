public class Square {
    Point point;
    int lengthSide;


    Square(Point point, int lengthSide){
        this.point = point;
        this.lengthSide = lengthSide;
    }

    Square(int x, int y, int lengthSide){
        this(new Point(x, y), lengthSide);
    }

    public String toString(){
        return "квадрат с точкой в " + point + " со стороной " + lengthSide;

    }

    public LomanayaLine getLomanaya(){
        Point a = new Point();
        Point b = new Point();
        Point c = new Point();
        Point d = new Point();



        a.x = point.x;
        a.y = point.y;
        b.x = point.x + lengthSide;
        b.y = point.y;
        c.x = b.x;
        c.y = b.y - lengthSide;
        d.x = c.x - lengthSide;
        d.y = c.y;
        return new LomanayaLine(a, b, c, d);
    }
}