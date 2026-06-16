package com.win;

public class Player2 extends Player1{
	private int health;
	private boolean isArmourSelected;
	
	public Player2(String name, String weapon, int health, boolean isArmourSelected) {
		super(name, weapon, health);
		this.health = health;
		this.isArmourSelected = isArmourSelected;
	}
	
	@Override
	public void damageByGun1() {
		this.health -= 20;
		if(this.health <= 0) {
			this.health = 0;
		}
		System.out.println("Armour is on, Got hit by Gun1. Health is reduced by 20. New Health is "+this.health);
		if(isArmourSelected = false) {
			this.health -= 30;
			if(this.health <= 0) 
			{
				this.health = 0;
			}
			else 
			{
				System.out.println("Armour is not on, Got hit by Gun1. Health is reduced by 30. New Health is "+this.health);
			}
		}
		if(this.health == 0) {
			System.out.println(getName()+" is Dead");
		}
	}
	
	@Override
	public void damageByGun2() {
		this.health -= 20;
		if(this.health <= 0) {
			this.health = 0;
		}
		System.out.println("Armour is on, Got hit by Gun1. Health is reduced by 40. New Health is "+this.health);
		if(isArmourSelected = false) {
			this.health -= 30;
			if(this.health <= 0) {
				this.health = 0;
			}
			else {
				System.out.println("Armour is not on, Got hit by Gun1. Health is reduced by 50. New Health is "+this.health);
			}
			
		}
		if(this.health == 0) {
			System.out.println(getName()+" is Dead");
		}
	}
	
	
	@Override
	public void heal() {
		// TODO Auto-generated method stub
		super.heal();
	}
}
