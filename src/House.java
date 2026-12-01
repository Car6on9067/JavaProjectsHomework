public class House {
    private final int floors;

    public House(int floors) {
        if (floors <= 0) {
            throw new IllegalArgumentException("Количество этажей должно быть положительным");
        }
        this.floors = floors;
    }

    public String toString() {
        return "Дом с " + floors + " этажами";
    }
}

