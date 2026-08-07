package sprint;

public class Chunks {

    public static int search(int[] sortedArray, int target) {
        if (sortedArray == null || sortedArray.length == 0) {
            return 0;
        }
        return searchHelper(sortedArray, target, 0, sortedArray.length - 1, 0);
    }
    
    private static int searchHelper(int[] sortedArray, int target, int left, int right, int steps) {
        if (left > right) {
            return steps;
        }
        
        int mid = left + (right - left) / 2;
        steps++;
        
        if (sortedArray[mid] == target) {
            return steps;
        } else if (target < sortedArray[mid]) {
            return searchHelper(sortedArray, target, left, mid - 1, steps);
        } else {
            return searchHelper(sortedArray, target, mid + 1, right, steps);
        }
    }
}