public final class Fraction {   //ДРОБЬ
    private final int numerator;
    private final int denominator;


    Fraction(int numerator, int denominator){
        if (denominator > 0){
            this.numerator = numerator;
            this.denominator = denominator;
        }
        else{
            throw new IllegalArgumentException("Знаменатель должен быть больше нуля");
        }

    }

    Fraction(int integer){
        this(integer, 1);
    }

    public String toString(){

        return numerator + "/" + denominator;
    }

    public Fraction sum(Fraction drob){ //Сумма
        int newNumerator = 0;
        int newDenomarator = 0;

        newDenomarator = this.denominator * drob.denominator;
        newNumerator = (this.numerator * drob.denominator) + (drob.numerator * this.denominator);

        return new Fraction(newNumerator, newDenomarator);
    }

    public Fraction sum(int integer){
        return this.sum(new Fraction(integer));
    }

    public Fraction minus(Fraction drob){
        int newNumerator = 0;
        int newDenomarator = 0;

        newDenomarator = this.denominator * drob.denominator;
        newNumerator = (this.numerator * drob.denominator) - (drob.numerator * this.denominator);

        return new Fraction(newNumerator, newDenomarator);
    }



    public Fraction minus(int integer){
        return this.minus(new Fraction(integer));
    }

    public Fraction multiply(Fraction drob){
        int newNumerator = 0;
        int newDenomarator = 0;

        newDenomarator = this.denominator * drob.denominator;
        newNumerator = this.numerator * drob.numerator;

        return new Fraction(newNumerator, newDenomarator);
    }

    public Fraction multiply(int integer){
        return this.sum(new Fraction(integer));
    }

    public Fraction div(Fraction drob){
        int newNumerator = 0;
        int newDenomarator = 0;

        newDenomarator = this.denominator * drob.numerator;
        newNumerator = this.numerator * drob.denominator;

        return new Fraction(newNumerator, newDenomarator);
    }

    public Fraction div(int integer){
        return this.sum(new Fraction(integer));
    }


}
