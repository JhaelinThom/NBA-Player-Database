package final_DSA_PROJECT;

import java.util.ArrayList;

/**
 * MergeSort utility class for sorting NBA players
 * Works with Player class from MainWindow
 */
public class MergeSort {
    
    /**
     * Sort players by name (alphabetically)
     */
    public static void sortByName(ArrayList<Player> players) {
        if (players.size() <= 1) return;
        
        mergeSortByName(players, 0, players.size() - 1);
    }
    
    /**
     * Recursive merge sort by name
     */
    private static void mergeSortByName(ArrayList<Player> players, int left, int right) {
        if (left < right) {
            int middle = left + (right - left) / 2;
            
            // Sort left half
            mergeSortByName(players, left, middle);
            
            // Sort right half
            mergeSortByName(players, middle + 1, right);
            
            // Merge the sorted halves
            mergeByName(players, left, middle, right);
        }
    }
    
    /**
     * Merge two sorted subarrays by name
     */
    private static void mergeByName(ArrayList<Player> players, int left, int middle, int right) {
        // Create temp arrays
        ArrayList<Player> leftArray = new ArrayList<>();
        ArrayList<Player> rightArray = new ArrayList<>();
        
        // Copy data to temp arrays
        for (int i = left; i <= middle; i++) {
            leftArray.add(players.get(i));
        }
        for (int i = middle + 1; i <= right; i++) {
            rightArray.add(players.get(i));
        }
        
        // Merge temp arrays back
        int i = 0, j = 0, k = left;
        
        while (i < leftArray.size() && j < rightArray.size()) {
            if (leftArray.get(i).name.compareTo(rightArray.get(j).name) <= 0) {
                players.set(k, leftArray.get(i));
                i++;
            } else {
                players.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }
        
        // Copy remaining elements
        while (i < leftArray.size()) {
            players.set(k, leftArray.get(i));
            i++;
            k++;
        }
        
        while (j < rightArray.size()) {
            players.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }
    
    /**
     * Sort players by PPG (descending order - highest first)
     */
    public static void sortByPPG(ArrayList<Player> players) {
        if (players.size() <= 1) return;
        
        mergeSortByPPG(players, 0, players.size() - 1);
    }
    
    /**
     * Recursive merge sort by PPG
     */
    private static void mergeSortByPPG(ArrayList<Player> players, int left, int right) {
        if (left < right) {
            int middle = left + (right - left) / 2;
            
            // Sort left half
            mergeSortByPPG(players, left, middle);
            
            // Sort right half
            mergeSortByPPG(players, middle + 1, right);
            
            // Merge the sorted halves
            mergeByPPG(players, left, middle, right);
        }
    }
    
    /**
     * Merge two sorted subarrays by PPG (descending order)
     */
    private static void mergeByPPG(ArrayList<Player> players, int left, int middle, int right) {
        // Create temp arrays
        ArrayList<Player> leftArray = new ArrayList<>();
        ArrayList<Player> rightArray = new ArrayList<>();
        
        // Copy data to temp arrays
        for (int i = left; i <= middle; i++) {
            leftArray.add(players.get(i));
        }
        for (int i = middle + 1; i <= right; i++) {
            rightArray.add(players.get(i));
        }
        
        // Merge temp arrays back (descending order - highest PPG first)
        int i = 0, j = 0, k = left;
        
        while (i < leftArray.size() && j < rightArray.size()) {
            if (leftArray.get(i).ppg >= rightArray.get(j).ppg) {
                players.set(k, leftArray.get(i));
                i++;
            } else {
                players.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }
        
        // Copy remaining elements
        while (i < leftArray.size()) {
            players.set(k, leftArray.get(i));
            i++;
            k++;
        }
        
        while (j < rightArray.size()) {
            players.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }
    
    /**
     * Search for players by name (binary search - requires sorted list)
     */
    public static Player searchByName(ArrayList<Player> sortedPlayers, String name) {
        return binarySearchByName(sortedPlayers, name, 0, sortedPlayers.size() - 1);
    }
    
    /**
     * Binary search helper
     */
    private static Player binarySearchByName(ArrayList<Player> players, String name, int left, int right) {
        if (left > right) {
            return null; // Not found
        }
        
        int middle = left + (right - left) / 2;
        int comparison = name.compareToIgnoreCase(players.get(middle).name);
        
        if (comparison == 0) {
            return players.get(middle); // Found
        } else if (comparison < 0) {
            return binarySearchByName(players, name, left, middle - 1); // Search left
        } else {
            return binarySearchByName(players, name, middle + 1, right); // Search right
        }
    }
    
    /**
     * Filter players by PPG threshold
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