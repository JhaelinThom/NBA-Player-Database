package final_DSA_PROJECT;

import java.util.ArrayList;

/**
 * BubbleSort utility class for sorting NBA players
 * Simple comparison-based sorting algorithm
 * Repeatedly swaps adjacent elements if they're in wrong order
 */
public class BubbleSort {
    
    /**
     * Sort players by name (alphabetically) using Bubble Sort
     */
    public static void sortByName(ArrayList<Player> players) {
        int n = players.size();
        boolean swapped;
        
        // Outer loop for each pass through the array
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            // Inner loop to compare adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                // Compare adjacent players by name
                if (players.get(j).name.compareTo(players.get(j + 1).name) > 0) {
                    // Swap if they're in wrong order
                    Player temp = players.get(j);
                    players.set(j, players.get(j + 1));
                    players.set(j + 1, temp);
                    swapped = true;
                }
            }
            
            // If no swaps occurred, array is already sorted
            if (!swapped) {
                break;
            }
        }
    }
    
    /**
     * Sort players by PPG (descending order) using Bubble Sort
     */
    public static void sortByPPG(ArrayList<Player> players) {
        int n = players.size();
        boolean swapped;
        
        // Outer loop for each pass through the array
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            // Inner loop to compare adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                // Compare adjacent players by PPG (descending)
                if (players.get(j).ppg < players.get(j + 1).ppg) {
                    // Swap if they're in wrong order
                    Player temp = players.get(j);
                    players.set(j, players.get(j + 1));
                    players.set(j + 1, temp);
                    swapped = true;
                }
            }
            
            // If no swaps occurred, array is already sorted
            if (!swapped) {
                break;
            }
        }
    }
    
    /**
     * Filter players by PPG threshold and sort using Bubble Sort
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
