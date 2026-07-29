package sprint;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
    
    public List<String> combN(int n) {
        List<String> result = new ArrayList<>();
        
        if (n <= 0 || n > 10) { // Can't have more than 10 digits (0-9)
            return result;
        }
        
        // Build combinations iteratively
        List<String> current = new ArrayList<>();
        current.add("");
        
        for (int position = 0; position < n; position++) {
            List<String> next = new ArrayList<>();
            for (String prefix : current) {
                int start = prefix.isEmpty() ? 0 : Character.getNumericValue(prefix.charAt(prefix.length() - 1)) + 1;
                // Calculate max digit we can choose at this position
                int maxDigit = 10 - (n - position);
                for (int digit = start; digit <= maxDigit; digit++) {
                    next.add(prefix + digit);
                }
            }
            current = next;
        }
        
        return current;
    }
}