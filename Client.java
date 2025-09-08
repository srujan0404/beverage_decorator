package beverages_decorator;

public class Client {

	public static void main(String[] args) {
		
		// Basic cappuccino
		Beverage coffee = new Cappuccino();
        System.out.println("Basic Cappuccino cost: " + coffee.cost());
		
		// Cappuccino with chocolate
		Beverage chocolateCappuccino = new ChocolateDecorator(new Cappuccino());
		System.out.println("Cappuccino with chocolate cost: " + chocolateCappuccino.cost());
		
		// Cappuccino with espresso shot
		Beverage espressoCappuccino = new EspressoShotDecorator(new Cappuccino());
		System.out.println("Cappuccino with espresso shot cost: " + espressoCappuccino.cost());
		
		// Cappuccino with both chocolate and espresso shot
		Beverage deluxeCappuccino = new ChocolateDecorator(new EspressoShotDecorator(new Cappuccino()));
		System.out.println("Deluxe cappuccino (chocolate + espresso) cost: " + deluxeCappuccino.cost());
		
		System.out.println();
		
		// Same with Latte
		Beverage basicLatte = new Latte();
		System.out.println("Basic Latte cost: " + basicLatte.cost());
		
		Beverage deluxeLatte = new ChocolateDecorator(new EspressoShotDecorator(new Latte()));
		System.out.println("Deluxe latte (chocolate + espresso) cost: " + deluxeLatte.cost());
		
		// Ultimate latte with all decorators
		Beverage ultimateLatte = new MilkFoamDecorator(new ChocolateDecorator(new EspressoShotDecorator(new Latte())));
		System.out.println("Ultimate latte (all add-ons) cost: " + ultimateLatte.cost());

	}

}