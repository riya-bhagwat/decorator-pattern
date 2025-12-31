public class caramel extends IngredientDecorator{
    Beverage beverage;
    public  caramel(Beverage beverage){
        this.beverage = beverage;
    }

    @Override
    public String getBeverageName(){
        return beverage.getBeverageName() + " with Caramel";
    }


    @Override
    public int getBeveragePrice(){
        return beverage.getBeveragePrice() + 4;
    }
}
