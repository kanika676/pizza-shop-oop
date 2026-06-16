package com.win;

public class Player1 {
	private String name;
	private String weapon;
	private int health;
	
	//args constructor
	public Player1(String name, String weapon, int health) {
		this.name = name;
		this.weapon = weapon;
		//this.health = health;
		//Limit health to 100. it cannot exceed the limit. 
		if(health < 0 || health >100) {
			System.out.println("Invalid Value, Health ramped up to 100");
			this.health = 100;
		}
		else {
			this.health = health;
		}
	}
	
	
	public void damageByGun1(){
		this.health -= 30;
		if(this.health <= 0) {
			this.health = 0;
		}
		System.out.println("Got hit by Gun 1, Health reduced by 30. New Health is " +this.health);
		if(this.health == 0) {
			System.out.println(getName()+" is dead!!!");
		}
	}
	
	public void damageByGun2(){
		this.health -= 50;
		if(this.health <= 0) {
			this.health = 0;
		}
		System.out.println("Got hit by Gun 2, Health reduced by 30. New Health is " +this.health);
		if(this.health == 0) {
			System.out.println(getName()+" is dead!!!");
		}
	}
	
	public void heal() {
		if(this.health <= 0 ) {
			System.out.println(getName()+" is dead. heal not possible");
		}
		else {
			this.health = 100;
			System.out.println("Health Pack Activated. Health score is : "+getHealth());
		}
	}
	//getters
	public String getName() {
		return this.name;
	}
	public String getWeapon() {
		return this.weapon;
	}
	public int getHealth() {
		return this.health;
	}
	
	//setters
	public void setName(String name) {
		this.name = name;
	}
	public void setWeapon(String weapon) {
		this.weapon = weapon;
	}
	public void setHealth(int health) {
		this.health = health;
	}
}
