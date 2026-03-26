package final_DSA_PROJECT;

/**
 * NBAPlayer class - represents an NBA player with PPG
 * 2024-25 NBA Season
 */
/**
 * Player class - represents an NBA player with PPG
 * Compatible with MainWindow GUI
 */
public class Player implements Comparable<Player> {

	public String name;
    public String team;
    public double ppg;
    
    /**
     * Constructor
     */
    public Player(String name, String team, double ppg) {
        this.name = name;
        this.team = team;
        this.ppg = ppg;
    }
    
    // Getters for name, team, and points 
    public String getName() { return name; }
    public String getTeam() { return team; }
    public double getPointsPerGame() { return ppg; }
    
    /**
     * Compare by name for sorting
     */
    @Override
    public int compareTo(Player other) {
        return this.name.compareTo(other.name);
    }
    
    /**
     * String representation and formatting
     */
    @Override
    public String toString() {
        return String.format("%s (%s) - %.1f PPG", name, team, ppg);
    }
    
    /**
     * Detailed stats string
     */
    public String getDetailedStats() {
        return String.format(
            "Player Name: %s\n" +
            "Team: %s\n" +
            "Points Per Game: %.1f",
            name, team, ppg
        );
    }
    
    public void getTime() {
    	
    	
    	
    }
}