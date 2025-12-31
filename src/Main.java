//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Beverage beverage=new Espresso();
    System.out.println(beverage.getBeverageName());
    System.out.println(beverage.getBeveragePrice());

    beverage = new Milk(beverage);
    System.out.println(beverage.getBeverageName());
    System.out.println(beverage.getBeveragePrice());

    beverage = new caramel(beverage);
    System.out.println(beverage.getBeverageName());
    System.out.println(beverage.getBeveragePrice());
}
