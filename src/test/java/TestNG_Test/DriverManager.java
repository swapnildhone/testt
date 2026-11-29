package TestNG_Test;

import java.util.Map;
import java.util.*;

public class DriverManager {

    private static DriverManager instance;

    private DriverManager() {
    }

    public static DriverManager getInstance() {
        if (instance == null) {
            instance = new DriverManager();
        }
        return instance;
    }
    
    
    public static void main(String[] args) {

        String str = "programming";
        str = str.replace(" ", "").toLowerCase();

        HashMap<Character, Integer> map = new HashMap<>();

        // Count each character
        for(char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Print duplicates
        System.out.println("Duplicate characters: "+map);
        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
            if(entry.getValue() > 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

}
