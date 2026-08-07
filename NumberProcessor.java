Functional requirements
You need to implement a method processNumbers for class NumberProcessor that filters out integers less than 10 from a given list of integers and then uses the stream reduce method to calculate the product of the remaining numbers. The method should return an Optional.

Expected Code Snippet
NumberProcessor.java
package sprint;

// imports here

public class NumberProcessor {
    // solution code here
}
Usage
Main.java
import sprint.NumberProcessor;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        NumberProcessor processor = new NumberProcessor();
        List<Integer> numbers = Arrays.asList(3, 5, 12, 20, 7, 10);

        Optional<Integer> result = processor.processNumbers(numbers);
        System.out.println(result);
    }

}
Build and run
$> javac -d build Main.java
$> java -cp ./build Main
2400