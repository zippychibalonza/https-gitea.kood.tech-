package sprint;

import java.util.Arrays;

public class AnagramChecker {
    
    public static boolean areAnagrams(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return false;
        }
        
        String cleaned1 = str1.replaceAll("\\s+", "").toLowerCase();
        String cleaned2 = str2.replaceAll("\\s+", "").toLowerCase();
        
        if (cleaned1.length() != cleaned2.length()) {
            return false;
        }
        
        char[] charArray1 = cleaned1.toCharArray();
        char[] charArray2 = cleaned2.toCharArray();
        
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        
        return Arrays.equals(charArray1, charArray2);
    }
}