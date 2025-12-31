public class Milk extends IngredientDecorator{
    Beverage beverage;
    public  Milk(Beverage beverage){
        this.beverage = beverage;
    }

    @Override
    public String getBeverageName(){
        return beverage.getBeverageName() + " with milk";
    }


    @Override
    public int getBeveragePrice(){
        return beverage.getBeveragePrice() + 2;
    }
}
