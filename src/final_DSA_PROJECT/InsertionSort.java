package final_DSA_PROJECT;

import java.util.ArrayList;

/**
 * InsertionSort utility class for sorting NBA players
 * Efficient for small datasets or nearly sorted data
 */
public class InsertionSort {
    
    /**
     * Sort players by name (alphabetically) using Insertion Sort
     */
    public static void sortByName(ArrayList<Player> players) {
        int n = players.size();
        
        for (int i = 1; i < n; i++) {
            Player key = players.get(i);
            int j = i - 1;
            
            // Move elements greater than key one position ahead
            while (j >= 0 && players.get(j).name.compareTo(key.name) > 0) {
                players.set(j + 1, players.get(j));
                j--;
            }
            players.set(j + 1, key);
        }
    }
    
    /**
     * Sort players by PPG (descending order) using Insertion Sort
     */
    public static void sortByPPG(ArrayList<Player> players) {
        int n = players.size();
        
        for (int i = 1; i < n; i++) {
            Player key = players.get(i);
            int j = i - 1;
            
            // Move elements smaller than key one position ahead (for descending)
            while (j >= 0 && players.get(j).ppg < key.ppg) {
                players.set(j + 1, players.get(j));
                j--;
            }
            players.set(j + 1, key);
        }
    }
    
    /**
     * Filter players by PPG threshold and sort using Insertion Sort
     */
    public static ArrayList<Player> filterByPPG(ArrayList<Player> players, double threshold) {
        ArrayList<Player> filtered = new ArrayList<>();
        
        for (Player player : players) {
            if (player.ppg >= threshold) {
                filtered.add(player);
            }
        }
        
        // Sort filtered results by PPG (highest first)
        sortByPPG(filtered);
        
        return filtered;
    }
}
