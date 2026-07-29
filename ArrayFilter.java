package sprint;

import java.util.ArrayList;

public class ArrayFilter {
    
    public int[][] filterBySum(int[][] array, int value) {
        if (array == null || array.length == 0) {
            return new int[0][0];
        }
        
        
        ArrayList<int[]> validRows = new ArrayList<>();
        
        for (int[] subArray : array) {
            if (sumArray(subArray) >= value) {
                validRows.add(subArray);
            }
        }
        
       
        int[][] result = new int[validRows.size()][];
        for (int i = 0; i < validRows.size(); i++) {
            result[i] = validRows.get(i);
        }
        
        return result;
    }
    
    private int sumArray(int[] arr) {
        if (arr == null) {
            return 0;
        }
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
}