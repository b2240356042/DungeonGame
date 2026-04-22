package b2240356042;

public abstract class Room {
	private int row;
	private int col;
	
	
	public Room(int row , int col ) {
		this.col = col;
		this.row = row;
		
		
	}
	
	public int getRow() {
		return row; 
	}
    public int getCol() {
    	return col;
    }
	public abstract void applyEffect(Player player); 
	public abstract void undoEffect(Player player); 
		
	
	
}

 class TrapRoom extends Room{
	 private int damage = 20 ;
	 private int damageTaken;
	 private boolean wasShieldBroke;
	 private int brokenShield;

	public TrapRoom(int row, int col) {
		super(row, col);
		
	}

	
	public void applyEffect(Player player) {
		if(player.getActiveShield() > 0) {
			
			wasShieldBroke = true;
			brokenShield = player.getActiveShield();
			
			if(damage - brokenShield <= 0 ) {
				damageTaken = 0;
				
			}else {
				damageTaken -= (damage - brokenShield); 
			}
		}else {
			
			wasShieldBroke = false;
			damageTaken = damage;
			
		}
		
		player.takeDamage(damageTaken);
		
		
	}

	
	
	public void undoEffect(Player player) {
		
		player.increaseHealth(damageTaken);
		
		if (wasShieldBroke == true) {
			player.setActiveShield(brokenShield);
			
		}
				
	}

}
 
 
class ExitRoom extends Room {

		public ExitRoom(int row, int col) {
			super(row, col);
			
		}

		
		public void applyEffect(Player player) {
			
			
		}
		
		public void undoEffect(Player player) {
			
			
		}
		
	}





class KeyRoom extends Room{
	public KeyRoom(int row , int col) {
		
		super(row , col );
	
	}
	
	public void applyEffect(Player player) {
		
		player.setHasKey(true);
	
	}
	
	public void undoEffect(Player player) {
		
		
		player.setHasKey(false);
	
	}
}


class HealingRoom extends Room {
	
	int heal= 15;
	int healingValue;

	public HealingRoom(int row, int col) {
		super(row, col);
		
		
	}
	
	public void applyEffect(Player player) {
		int current = player.getCurrentHealth();
		int max = player.getMaxHealth();
		
		if(current + heal > max) {
			healingValue = max - current;
			
		}else {
			
			healingValue = heal;
			
		}
		
		player.setCurrentHealth(current + healingValue);
		
		
	}
	
	public void undoEffect(Player player) {
		
		player.takeDamage(healingValue);
		
		healingValue = 0;
		
		
	}
	
	
}


class MonsterRoom extends Room  {
	
	private int damage = 30;
	private int takenDamage;
	private boolean wasShieldBroke ;
	private int brokenShield ;
	
	public MonsterRoom(int row , int col ) {
		super(row,col );
		
	}
	

	@Override
	public void applyEffect(Player player) {
		int current =  player.getCurrentHealth();
		
		if(player.getActiveShield() > 0) {
			wasShieldBroke = true;
			brokenShield = player.getActiveShield();
			
			
			if (damage - brokenShield <=  0) {
				takenDamage = 0;
			}else {
				
				wasShieldBroke = false;
				takenDamage = damage - brokenShield;
				
			}
			
			player.setActiveShield(0);
			
			
		}else {
			wasShieldBroke = false;
			takenDamage = damage;
			
		}
		player.setCurrentHealth(current - takenDamage);
		
	}
	
	public void undoEffect(Player player) {
		
		//The code which is increasing health to reach previous health value 
		player.increaseHealth(takenDamage);
		
		if(wasShieldBroke == true ) {
			
			//The code which is increasing health to reach previous shield value
			player.setActiveShield(brokenShield);
			
		}
		
		wasShieldBroke = false;
		brokenShield = 0;
		takenDamage = 0;
		
		
	}
}

class EmptyRoom extends Room {

	public EmptyRoom(int row, int col) {
		super(row, col);
		
		
		}

	public void applyEffect(Player player) {
		
		
	}


	public void undoEffect(Player player) {
		
		
	}
	
}


