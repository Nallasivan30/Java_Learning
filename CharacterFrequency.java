import java.util.HashMap;            // Import HashMap class to store character-count pairs

public class CharacterFrequency {    // Class declaration
    public static void main(String[] args) {    // Main method – program starts here
        
        String s = "abracadabra";    // Input string whose characters we want to count
        
        HashMap<Character, Integer> map = new HashMap<>();  
        // Create a HashMap where:
        // Key   → Character
        // Value → Number of times it appears
        
        for (char c : s.toCharArray()) {  
            // Convert string to array of characters and loop through each character 'c'
            
            map.put(c, map.getOrDefault(c, 0) + 1);  
            // getOrDefault(c, 0): if 'c' exists, return its count; if not, return 0
            // +1: increase count
            // put(...): store the updated count back in the map
        }
        
        System.out.println(map);  
        // Print the final HashMap showing each character and its frequency
    }
}
