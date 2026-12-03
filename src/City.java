import java.util.Arrays;

public class City {
    String name;
    Path[] pathes;

    City(String name, Path...pathes){
        this.name = name;
        this.pathes = Arrays.copyOf(pathes, pathes.length);
    }
    City(String name){
        this(name, new Path[0]);
    }

    public void addPath(int price, City city) {
        for (Path path : pathes) {
            if (path.city == city) {
                path.price = price;
                return;
            }
        }
        pathes = Arrays.copyOf(pathes, pathes.length + 1);
        pathes[pathes.length - 1] = new Path(price, city);
    }

    public void removePath(City city) {
        for (int i = 0; i < pathes.length; i++) {
            if (pathes[i].city == city) {
                Path[] newPathes = new Path[pathes.length - 1];

                System.arraycopy(pathes, 0, newPathes, 0, i);
                System.arraycopy(pathes, i + 1, newPathes, i, pathes.length - i - 1);

                pathes = newPathes;
                return;
            }
        }
    }

    @Override
    public String toString(){
        String result = "";
        result += name + " ";
        if (pathes != null){
            result += Arrays.toString(pathes);
        }
        return result;
    }
}