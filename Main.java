package b2240356042;
import java.io.PrintWriter;
import java.util.List;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
	
	static int maxHealthPossible = -1;
	static boolean keyRoomExist = false;
	
	static int N , M;
	static Room[][] dungeon;	
	static boolean[][] visited;
	static List<String> bestPath = null; 
	static int maxRemainingHealth = -1;
	
	public static void main  (String[] args) {
		try {
		    Scanner scan = new Scanner(new File(args[0]));
		    
		    // First line in the output we read it.
		    N = scan.nextInt();
		    M = scan.nextInt();
		    
		    // We create a room with dimensions N * M 
		    dungeon = new Room[N][M];
		    visited = new boolean[N][M];
		    
		    int initialHealth = scan.nextInt();
		    Player player = new Player(initialHealth);
		    
		    int startRow = scan.nextInt();
		    int startCol = scan.nextInt();
		    
		    int endRow = scan.nextInt();
		    int endCol = scan.nextInt();
		    
		    scan.nextLine();
		    
		    // We define the room with their type whether room is valid or not.
		    for (int i = 0; i < N; i++) {
		        
		        for (int j = 0; j < M; j++) {
		            String roomType = scan.next();
		            
		            
		            switch(roomType) {
		            
		            case "H" :
		            	dungeon[i][j] = new HealingRoom(i , j);
		            	break;
		            	
		            case "T" :
		            	dungeon[i][j] = new TrapRoom(i , j);
		            	break;
		            	
		            case "M" :
		            	dungeon[i][j] = new MonsterRoom(i , j);
		            	break;
		            	
		            case "A" :
		            	dungeon[i][j] = new ArtifactRoom(i, j, roomType);
		            	break;
		            	
		            case "L" :
		            	dungeon[i][j] = new ArtifactRoom(i, j, roomType);
		            	break;
		            	
		            case "B" :
		            	dungeon[i][j] = new ArtifactRoom(i, j, roomType);
		            	break;
		            	
		            case "K" :
		            	dungeon[i][j] = new KeyRoom(i , j);
		            	keyRoomExist = true;
		            	break;
		            	
		            case "E"  :
		            	dungeon[i][j] = new EmptyRoom(i , j);
		            	break;
		            	
		            case "X" :
		            	dungeon[i][j] = new ExitRoom(i , j);
		            	break;
		            
		            	default :
		            		dungeon[i][j] = new EmptyRoom(i , j);
			            	break;
		            }
		            
		            
		    		
		    		
		        }
		        
		    }
		    
		    
		    List<String> currentPath = new ArrayList<>();
            visited[startRow][startCol] = true;
            
            currentPath.add("( 0 , 0 , " + player.getCurrentHealth() + " )");
            findPath(startRow , startCol , player, currentPath);
    		currentPath.add("( " + startRow + startCol  +" )");
    		
    		
    		printResult(player , args[1]);
		    
		    
		    
		    
		} catch (FileNotFoundException e) {
		    System.out.println("Hata: " + args[0] + " dosyası bulunamadı!");
		    
		}
		
		
		
		
		
		

	}
		
		//This method is finding new paths by recording and backtracking. 
		public static void findPath(int r , int c , Player player , List<String> currentPath) {
		
			// Our room is exit or not with key control.
			if (dungeon [r][c] instanceof ExitRoom ) {
				if (player.getHasKey() == true) {
				
					updateBestPath (currentPath , player.getCurrentHealth());
					return;
				}else {
				
					return;
				}
			}
			
			
			// The part of UP , RİGHT , DOWN , LEFT
			int[] rowDirection = {-1,0,1,0};
			int[] colDirection = {0,1,0,-1};
		
			for (int i = 0 ; i<4 ; i++) {
			
				int nextRow = r + rowDirection[i];
				int nextCol = c + colDirection[i];
			
				if (nextRow >= 0 && nextRow < N && nextCol >= 0 && nextCol < M && !visited[nextRow][nextCol]) {
					int oldHealth = player.getCurrentHealth();
					int oldShield = player.getActiveShield();
					boolean oldKey = player.getHasKey();
					
					dungeon[nextRow][nextCol].applyEffect(player);
					
					if (player.getCurrentHealth() > 0 ) {
						
						visited[nextRow][nextCol] = true;
						currentPath.add("( " + nextRow + " , " + nextCol + " , " +  player.getCurrentHealth() + " )");
						
						
						// Recursion for finding a way with no die 
						findPath(nextRow , nextCol , player , currentPath);
						
						visited[nextRow][nextCol] = false;
						currentPath.remove(currentPath.size() - 1);
						
						
						
					}
					// We are doing the undo effect in here.
					// İf die go back through the way 
					player.setCurrentHealth(oldHealth);
					player.setActiveShield(oldShield);
		            player.setHasKey(oldKey);
				}
			}
		
		
		
	}
		
	public static void updateBestPath(List<String> currentPath , int currentHealth) {
		
		// If our path is more efficient than previous one update it.
		if(bestPath == null || currentHealth > maxRemainingHealth) {
			maxRemainingHealth = currentHealth;
			bestPath = new ArrayList<>(currentPath);
			
		}else if (currentHealth == maxRemainingHealth) {
			
			if(currentPath.size() < bestPath.size()) {
				
				bestPath = new ArrayList<>(currentPath);
				
			}
		}
		
		
	}	
	
	public static void printResult(Player player, String outputFileName) {

	    try (PrintWriter writer = new PrintWriter(new File(outputFileName))) {
	        
	        if (bestPath == null) {
	            writer.println("RESULT : FAILURE");
	            writer.println("MAX_HEALTH : " + player.getMaxHealth());
	            

	            if (!keyRoomExist) {
	                writer.println("REASON : No key found.");
	            } else {
	                writer.println("REASON : Player died before reaching exit.");
	            }
	        } else {
	            writer.println("RESULT : SUCCESS");
	            writer.println("MAX_HEALTH : " + player.getMaxHealth());
	            writer.println("REMAINING_HEALTH : " + maxRemainingHealth);
	            writer.println("STEPS : " + (bestPath.size() - 1));

	            writer.println("PATH : ");
	            for (int i = 0; i < bestPath.size(); i++) {
	                writer.print(bestPath.get(i));
	                if (i < bestPath.size() - 1) {
	                    writer.print(" -> ");
	                }
	            }
	            writer.println(); 
	        }
	        
	    } catch (Exception e) {
	        System.out.println("Dosya yazma hatası: " + e.getMessage());
	    }
	}
}	
