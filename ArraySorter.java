package sprint;

public class ArraySorter {
    public double[] sortArray(double[] arr) {
       
        if (arr == null || arr.length <= 1) {
            return arr;
        }
        
       
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                
                if (arr[j] > arr[j + 1]) {
                   
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        
        return arr;
    }
}