public class Pistol {
    private int bulletsAmount;
    private final int maxBulletsAmount;

    Pistol(int bulletsAmount, int maxBulletsAmount){
        this.bulletsAmount = bulletsAmount;
        this.maxBulletsAmount = maxBulletsAmount;
    }

    Pistol(int maxBulletsAmount){
        this(5, maxBulletsAmount);
    }

    Pistol(){
        this(5, 5);
    }

    public int getMaxBulletsAmount(){
        System.out.print("Максимальный объем магазина: ");
        return maxBulletsAmount;
    }

    public int getBulletsAmount(){
        System.out.print("Сейчас в магазине всего : ");
        return bulletsAmount;
    }

    public int reload(int bulletsAmount){
        if (bulletsAmount < 0){
            throw new IllegalArgumentException("Нельзя передать отрицательное количество патронов");
        }

        if(bulletsAmount > maxBulletsAmount){
            this.bulletsAmount = maxBulletsAmount;
            return maxBulletsAmount - bulletsAmount;
        }

        this.bulletsAmount = bulletsAmount;
        return 0;
    }

    public int unload(){
        bulletsAmount = 0;
        return bulletsAmount;
    }

    public String getAmountStatus(){

        if (bulletsAmount > 0){
            return "Пистолет заряжен";
        }
        else {
            return "Пистолет разряжен";
        }

    }

    public void TakeShot(){
        if (bulletsAmount > 0){
            System.out.println("Bah!");
            bulletsAmount--;
        }
        else {
            System.out.println("Klazc!");
        }
    }

    @Override
    public String toString() {
        return "Пистолет с " + bulletsAmount + " патрон";
    }
}