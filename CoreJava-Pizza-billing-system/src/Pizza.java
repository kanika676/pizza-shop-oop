public class Pizza {
	private int price;
	private boolean veg;
	private int extraCheese = 100;
	private int extraToppings = 150;
	private int packingCharges = 30;
	
	public Pizza (boolean veg) {  
		//constructor
		this.veg = veg;
		if(this.veg) {
			this.price = 300;
		}
		else {
			this.price = 400;
		}
	}
	
//	public void getPizzaPrice() {
//		System.out.println("Pizza Variant price : " + this.price);
//	}
	
	public void addExtraCheese() {
		System.out.println("Extra Cheese added");
		this.price = price + extraCheese;
	}
	
	public void addExtraTopping() {
		System.out.println("Extra Toppings Added");
		this.price = price + extraToppings;
	}
	
	public void takeAway() {
		System.out.println("Extra packing charges");
		this.price = price + packingCharges;
	}
	
	public void getBill() {
		System.out.println("Total Price : " + price);
	}
	
	
}
