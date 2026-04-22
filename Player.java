package b2240356042;

public class Player {
	private int currentHealth;
	private int maxHealth;
	private boolean hasKey;
	private int activeShield;
	
	public Player(int starterHealth) {
		this.currentHealth = starterHealth;
		this.maxHealth = starterHealth;
		this.hasKey = false;
		this.activeShield = 0;
		
	}
	
	public void setHasKey(boolean status) {
		this.hasKey = status;
		
	}
	
	public boolean getHasKey () {
		return hasKey;
		
	}
	
	public void takeDamage(int damage) {
		
		this.currentHealth -= damage;
		
	}
	
	public void setActiveShield(int shield) {
		this.activeShield = shield;
	}
	
	public int getActiveShield() {
		return this.activeShield;
	}
		
	
	public int increaseHealth(int amount) {
		return this.currentHealth += amount;
		
	}
	
	public int getMaxHealth() {
		return this.maxHealth;
		
	}
	
	public void setCurrentHealth(int health) {
		this.currentHealth = health;
	}
	
	public int getCurrentHealth() {
		return this.currentHealth;
		
	}
	
	
	
	
	
	
	
	
}
