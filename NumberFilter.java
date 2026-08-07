package sprint;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class NumberFilter {
    private List<Integer> numbers;
    
    public NumberFilter(int count, long seed) {
        this.numbers = generateRandomNumbers(count, seed);
    }
    
    private List<Integer> generateRandomNumbers(int count, long seed) {
        List<Integer> result = new ArrayList<>();
        Random random = new Random(seed);
        
        for (int i = 0; i < count; i++) {
            // Generate random number between -1000 and 1000 inclusive
            result.add(random.nextInt(2001) - 1000);
        }
        
        return result;
    }
    
    public List<Integer> getAllPrimeNumbers() {
        List<Integer> primes = new ArrayList<>();
        
        for (int num : numbers) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }
        
        return primes;
    }
    
    private boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        
        if (num == 2) {
            return true;
        }
        
        if (num % 2 == 0) {
            return false;
        }
        
        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        
        return true;
    }
    
    public List<Integer> getDivisibleBy3ButNot5() {
        List<Integer> result = new ArrayList<>();
        
        for (int num : numbers) {
            if (num % 3 == 0 && num % 5 != 0) {
                result.add(num);
            }
        }
        
        return result;
    }
    
    public List<Integer> getSortedRemainingNumbers() {
        List<Integer> remaining = new ArrayList<>();
        
        for (int num : numbers) {
            if (num % 3 != 0 && num % 5 != 0) {
                remaining.add(num);
            }
        }
        
        // Sort in descending order using bubble sort
        for (int i = 0; i < remaining.size() - 1; i++) {
            for (int j = 0; j < remaining.size() - i - 1; j++) {
                if (remaining.get(j) < remaining.get(j + 1)) {
                    int temp = remaining.get(j);
                    remaining.set(j, remaining.get(j + 1));
                    remaining.set(j + 1, temp);
                }
            }
        }
        
        return remaining;
    }
    
    public double computeAverageOfRemainingNumbers() {
        List<Integer> remaining = getSortedRemainingNumbers();
        
        if (remaining.isEmpty()) {
            return 0.0;
        }
        
        long sum = 0;
        for (int num : remaining) {
            sum += num;
        }
        
        return (double) sum / remaining.size();
    }
}