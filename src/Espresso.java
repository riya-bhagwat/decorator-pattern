public class Espresso extends Beverage{
    public Espresso(){
        BeverageName = "Espresso Coffee";
    }

    @Override
    public int getBeveragePrice(){
        return 10;
    }
}
