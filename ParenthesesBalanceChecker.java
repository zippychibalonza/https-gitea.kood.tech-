package sprint;

public class ParenthesesBalanceChecker {
    
    public boolean isBalanced(String str) {
        if (str == null) {
            return false;
        }
        return checkBalance(str, 0, 0);
    }
    
    private boolean checkBalance(String str, int index, int balance) {
        if (balance < 0) {
            return false;
        }
        
        if (index == str.length()) {
            return balance == 0;
        }
        
        char currentChar = str.charAt(index);
        
        if (currentChar == '(') {
            return checkBalance(str, index + 1, balance + 1);
        } else if (currentChar == ')') {
            return checkBalance(str, index + 1, balance - 1);
        } else {
            return checkBalance(str, index + 1, balance);
        }
    }
}