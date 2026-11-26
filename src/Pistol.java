public class Pistol {
    int bulletsAmount;

    Pistol(int bulletsAmount){
        this.bulletsAmount = bulletsAmount;
    }

    Pistol(){
        this(5);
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