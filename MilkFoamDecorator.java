package beverages_decorator;

public class MilkFoamDecorator extends BeverageDecorator {
    
    public MilkFoamDecorator(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public int cost() {
        return beverage.cost() + 3;
    }
}
