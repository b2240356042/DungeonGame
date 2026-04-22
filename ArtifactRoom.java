package b2240356042;

public class ArtifactRoom extends Room {
	
	private String artifactType;
	private int currentShield;
	
	public ArtifactRoom(int row , int col , String type) {
		
		super(row ,col );
		this.artifactType = type;
		
	}
	
	
	
	public void applyEffect(Player player) {
		
		if (this.artifactType == "L" ) {
			
			player.increaseHealth(10);
			
		}else if(this.artifactType == "A" ) {
			
			player.setActiveShield(6);
			
			
		}else if(this.artifactType == "B" ) {
			
			player.setActiveShield(4);
			
		}
	
	}
	
	public void undoEffect(Player player) {}
}
