package com.win;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Player1 alpha  = new Player1("Alisia", "m4", 100);

		
		
		
		
		
		Player2 gamma = new Player2("Elliana", "Jet" , 85, false);
		alpha.damageByGun2();
		gamma.damageByGun1();
		alpha.damageByGun1();
		gamma.damageByGun1();
		alpha.damageByGun1();
		alpha.heal();
		gamma.damageByGun2();
		gamma.heal();
	}

}
