public class StraightLine { //(ПРЯМАЯ ЛИНИЯ)
    private Point firstCoord;
    private Point lastCoord;

    StraightLine(Point firstCoord, Point lastCoord){
        this.firstCoord = new Point(firstCoord.x, firstCoord.y);
        this.lastCoord = new Point(lastCoord.x, lastCoord.y);
    }

    StraightLine(int x1, int y1, int x2, int y2){
        this(new Point(x1, y1), new Point(x2, y2));
    }

    StraightLine(){
        this(null, null);
    }

    public void setFirstCoord(Point p){
        if (p != null){
            this.firstCoord = new Point(p.x, p.y);
        }
        else {
            throw new IllegalArgumentException("Новая точка не должна быть пустой");
        }
    }

    public void setFirstCoord(int x, int y){
        this.firstCoord.x = x;
        this.firstCoord.y = y;
    }

    public Point getFirstCoord(){
        return new Point(firstCoord.x, firstCoord.y);
    }

    public Point getLastCoord(){
        return new Point(lastCoord.x, lastCoord.y);
    }
    public String toString(){
        return "Линия от " + firstCoord + ";" + lastCoord ;
    }

    public int pointDistance(){
        double result = 0;
        result = (lastCoord.x - firstCoord.x) * (lastCoord.x - firstCoord.x) + (lastCoord.y - firstCoord.y)  * (lastCoord.y - firstCoord.y);
        result = Math.sqrt(result);
        return (int)result;
    }
}
