import java.lang.reflect.Array;
import java.util.Arrays;

public class TwoWayCity extends City{ //ГОРОД С ДВУСТОРОННЕЙ ДОРОГОЙ 2.1.3

    public TwoWayCity(String name, Path... path){
        super(name, path);
    }

    public TwoWayCity(String name){
        super(name);
    }

    @Override
    public void addPath(int price, City city){
        if (city == null) {
            return;
        }

        super.addPath(price, city);

        if(city instanceof TwoWayCity){
            ((TwoWayCity) city).addPathParent(price, this);
        }
        else{
            city.addPath(price, this);
        }


    }

    private void addPathParent(int price, City city){
        super.addPath(price, city);


    }
}
