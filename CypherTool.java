import java.util.Scanner;

public class CypherTool {

    public static class InputData {
    public String operation;
    public String cypher;
    public String message;

    public InputData(String operation, String cypher, String message) {
        this.operation = operation;
        this.cypher = cypher;
        this.message = message;
    }
}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Cypher Tool!");
        System.out.println("Type 'exit' at any prompt to quit.\n");

        while (true) {

            InputData input = getInput();
            if (input == null) break;

            String operation = input.operation;
            String cypher = input.cypher;
            String message = input.message;
            
            boolean encrypt = operation.equals("1");
            String result = "";

            switch (cypher) {
                case "1":
                    if(encrypt) {
                        result = encryptRot13(message);
                        System.out.println("\nEncrypted message (ROT13): " + result);
                    } else {
                        result = decryptRot13(message);
                        System.out.println ("\nDecrypted message (ROT13): " + result);
                    }
                    break;
                case "2":
                    if (encrypt) {
                        result = encryptAtbash(message);
                        System.out.println("\nEncrypted message (Atbash): " + result);
                    } else {
                        result = decryptAtbash(message);
                        System.out.println("\nDecrypted message (Atbash): " + result);
                    }
                    break;
                case "3":
                    if (encrypt) {
                        result = encryptCaesar(message, 3);
                        System.out.println("\nEncrypted message (Caesar, shift 3): " + result);
                    } else {
                        result = decryptCaesar(message, 3);
                        System.out.println("\nDecrypted message (Caesar, shift 3): " + result);
                    }
                    break;
            }

            System.out.println();
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    public static InputData getInput() {
    Scanner scanner = new Scanner(System.in);

    String operation = "";
    while (true) {
        System.out.println("Select operation:\n1. Encrypt\n2. Decrypt");
        System.out.print("> ");
        operation = scanner.nextLine().trim();

        if (operation.equalsIgnoreCase("exit")) return null;
        if (operation.equals("1") || operation.equals("2")) break;

        System.out.println("Invalid input. Please enter 1 or 2.\n");
    }

    String cypher = "";
    while (true) {
        System.out.println("\nSelect cypher:\n1. ROT13\n2. Atbash\n3. Caesar Cipher (shift of 3)");
        System.out.print("> ");
        cypher = scanner.nextLine().trim();

        if (cypher.equalsIgnoreCase("exit")) return null;
        if (cypher.equals("1") || cypher.equals("2") || cypher.equals("3")) break;

        System.out.println("Invalid input. Please enter 1, 2, or 3.\n");
    }

    String message = "";
    while (true) {
        System.out.println("\nEnter the message:");
        System.out.print("> ");
        message = scanner.nextLine().trim();

        if (message.equalsIgnoreCase("exit")) return null;
        if (!message.isEmpty()) break;

        System.out.println("Invalid input. Message cannot be empty.\n");
    }

    return new InputData(operation, cypher, message);
}

    public static String encryptRot13(String s) {
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char) ('A' + (c - 'A' + 13) % 26));
            } else if (Character.isLowerCase(c)) {
                result.append((char) ('a' + (c - 'a' + 13) % 26));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String decryptRot13(String s) {
        return encryptRot13(s);
    }

    public static String encryptAtbash(String s) {
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char) ('Z' - (c - 'A')));
            } else if (Character.isLowerCase(c)) {
                result.append((char) ('z' - (c - 'a')));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String decryptAtbash(String s) {
        return encryptAtbash(s);
    }

    public static String encryptCaesar(String s, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char) ('A' + (c - 'A' + shift) % 26));
            } else if (Character.isLowerCase(c)) {
                result.append((char) ('a' + (c - 'a' + shift) % 26));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String decryptCaesar(String s, int shift) {
        return encryptCaesar(s, 26 - shift);
    }
}