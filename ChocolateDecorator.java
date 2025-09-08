package beverages_decorator;

public class ChocolateDecorator extends BeveragecDecorator {
    
    public ChocolateDecorator(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public int cost() {
        return beverage.cost() + 5;
    }
}
