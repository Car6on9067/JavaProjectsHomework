import java.util.Arrays;

public class City {
    String name;
    Path[] pathes;

    City(String name, Path...pathes){
        this.name = name;
        this.pathes = pathes;
    }
    City(String name){
        this(name, null);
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