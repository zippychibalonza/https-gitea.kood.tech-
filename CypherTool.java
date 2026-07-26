import java.util.Scanner;

public class CypherTool {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Cypher Tool!");
        System.out.println("Type 'exit' at any prompt to quit.\n");

        while (true) {
            System.out.println("Select operation:");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.print("> ");
            String operation = scanner.nextLine().trim();

            if (operation.equalsIgnoreCase("exit")) break;

            if (!operation.equals("1") && !operation.equals("2")) {
                System.out.println("Invalid input. Please enter 1 or 2.\n");
                continue;
            }

            System.out.println("\nSelect cypher:");
            System.out.println("1. ROT13");
            System.out.println("2. Atbash");
            System.out.println("3. Caesar Cipher (shift of 3)");
            System.out.print("> ");
            String cypher = scanner.nextLine().trim();

            if (cypher.equalsIgnoreCase("exit")) break;

            if (!cypher.equals("1") && !cypher.equals("2") && !cypher.equals("3")) {
                System.out.println("Invalid input. Please enter 1, 2, or 3.\n");
                continue;
            }

            System.out.println("\nEnter the message:");
            System.out.print("> ");
            String message = scanner.nextLine().trim();

            if (message.equalsIgnoreCase("exit")) break;

            if (message.isEmpty()) {
                System.out.println("Invalid input. Message cannot be empty.\n");
                continue;
            }

            boolean encrypt = operation.equals("1");
            String result = "";

            switch (cypher) {
                case "1":
                    result = encryptRot13(message);
                    System.out.println("\nEncrypted message (ROT13): " + result);
                    break;
                case "2":
                    result = encryptAtbash(message);
                    System.out.println("\nEncrypted message (Atbash): " + result);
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