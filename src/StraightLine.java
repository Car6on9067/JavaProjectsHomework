public class StraightLine { //(ПРЯМАЯ ЛИНИЯ)
    Point firstCoord;
    Point lastCoord;

    StraightLine(Point firstCoord, Point lastCoord){
        this.firstCoord = firstCoord;
        this.lastCoord = lastCoord;
    }

    StraightLine(int x1, int y1, int x2, int y2){
        this(new Point(x1, y1), new Point(x2, y2));
    }

    StraightLine(){
        this(null, null);
    }

    public String toString(){
        return "Линия от " + firstCoord + ";" + lastCoord;
    }

    public int pointDistance(){
        double result = 0;
        result = (lastCoord.x - firstCoord.x) * (lastCoord.x - firstCoord.x) + (lastCoord.y - firstCoord.y)  * (lastCoord.y - firstCoord.y);
        result = Math.sqrt(result);
        return (int)result;
    }
}
