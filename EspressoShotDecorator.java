package beverages_decorator;

public class EspressoShotDecorator extends BeverageDecorator {
    
    public EspressoShotDecorator(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public int cost() {
        return beverage.cost() + 8; // adding 8 for espresso shot
    }
}
