public class Path {
    int price;
    City city;


    Path(int price, City city){
        this.price = price;
        this.city = city;
    }

    @Override
    public String toString(){
        return city.name + " - " + price;
    }
}
