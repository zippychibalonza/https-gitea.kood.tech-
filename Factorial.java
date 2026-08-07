Factorial Calculation
Functional requirements
You need to implement a class named Factorial with a method calculateFactorial that takes an integer n as input. The method returns the factorial of n. If n is negative, the method returns 0. You need to use recursion to solve this task.

Only recursive implementations will be accepted. You can't use for, while, and do-while loops in this task.

Expected Code Snippet
Factorial.java
package sprint;

public class Factorial {

    public int calculateFactorial(int n) {
        // solution code here
    }

}
Usage
Main.java
import sprint.Factorial;

public class Main {

    public static void main(String[] args) {
        Factorial calculator = new Factorial();
        System.out.println(calculator.calculateFactorial(5));
        System.out.println(calculator.calculateFactorial(-3));
    }

}
Build and run
$> javac -d build Main.java
$> java -cp ./build Main
120
0
Helpful tips
Factorial for 0 and 1 is 1.
Think about the base case: when should the recursion stop?
Carefully consider the recursive case: how should the problem be broken down into a smaller version of itself?
Useful links