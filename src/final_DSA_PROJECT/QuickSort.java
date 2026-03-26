package final_DSA_PROJECT;

import java.util.ArrayList;

/**
 * QuickSort utility class for sorting NBA players
 * Uses pivot-based divide and conquer approach
 */
public class QuickSort {
    
    /**
     * Sort players by name (alphabetically) using QuickSort
     */
    public static void sortByName(ArrayList<Player> players) {
        if (players.size() <= 1) return;
        quickSortByName(players, 0, players.size() - 1);
    }
    
    /**
     * Recursive QuickSort by name
     */
    private static void quickSortByName(ArrayList<Player> players, int low, int high) {
        if (low < high) {
            // Partition the array and get pivot index
            int pivotIndex = partitionByName(players, low, high);
            
            // Recursively sort elements before and after partition
            quickSortByName(players, low, pivotIndex - 1);
            quickSortByName(players, pivotIndex + 1, high);
        }
    }
    
    /**
     * Partition array by name for QuickSort
     */
    private static int partitionByName(ArrayList<Player> players, int low, int high) {
        // Choose rightmost element as pivot
        Player pivot = players.get(high);
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            // If current element is smaller than pivot
            if (players.get(j).name.compareTo(pivot.name) <= 0) {
                i++;
                // Swap elements
                Player temp = players.get(i);
                players.set(i, players.get(j));
                players.set(j, temp);
            }
        }
        
        // Swap pivot with element at i+1
        Player temp = players.get(i + 1);
        players.set(i + 1, players.get(high));
        players.set(high, temp);
        
        return i + 1;
    }
    
    /**
     * Sort players by PPG (descending) using QuickSort
     */
    public static void sortByPPG(ArrayList<Player> players) {
        if (players.size() <= 1) return;
        quickSortByPPG(players, 0, players.size() - 1);
    }
    
    /**
     * Recursive QuickSort by PPG
     */
    private static void quickSortByPPG(ArrayList<Player> players, int low, int high) {
        if (low < high) {
            // Partition the array and get pivot index
            int pivotIndex = partitionByPPG(players, low, high);
            
            // Recursively sort elements before and after partition
            quickSortByPPG(players, low, pivotIndex - 1);
            quickSortByPPG(players, pivotIndex + 1, high);
        }
    }
    
    /**
     * Partition array by PPG for QuickSort (descending order)
     */
    private static int partitionByPPG(ArrayList<Player> players, int low, int high) {
        // Choose rightmost element as pivot
        Player pivot = players.get(high);
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            // If current element is greater than pivot (for descending order)
            if (players.get(j).ppg >= pivot.ppg) {
                i++;
                // Swap elements
                Player temp = players.get(i);
                players.set(i, players.get(j));
                players.set(j, temp);
            }
        }
        
        // Swap pivot with element at i+1
        Player temp = players.get(i + 1);
        players.set(i + 1, players.get(high));
        players.set(high, temp);
        
        return i + 1;
    }
    
    /**
     * Filter players by PPG threshold and sort using QuickSort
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