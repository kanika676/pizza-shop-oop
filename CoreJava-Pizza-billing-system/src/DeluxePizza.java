public class DeluxePizza extends Pizza {
	
	public DeluxePizza (boolean veg) {
		//constructor from super class
		super(veg);
		super.addExtraCheese();
		super.addExtraTopping();
		super.takeAway();
		super.getBill();
	}
}
