import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class SymbolChecker {

    public static boolean isBalanced(String fileName) {
        Stack<Character> stack = new Stack<>();

        try (Scanner input = new Scanner(new File(fileName))) {
            while (input.hasNextLine()) {
                String line = input.nextLine();

                for (char ch : line.toCharArray()) {

                    // Opening symbols
                    if (ch == '(' || ch == '{' || ch == '[') {
                        stack.push(ch);
                    }

                    // Closing symbols
                    else if (ch == ')' || ch == '}' || ch == ']') {

                        if (stack.isEmpty()) {
                            System.out.println("Error: closing " + ch + " with no matching opener.");
                            return false;
                        }

                        char top = stack.pop();

                        if (!matches(top, ch)) {
                            System.out.println("Error: mismatch. Found " + ch + " but expected match for " + top);
                            return false;
                        }
                    }
                }
            }
        } 
        catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
            return false;
        }

        if (!stack.isEmpty()) {
            System.out.println("Error: unclosed symbol(s): " + stack);
            return false;
        }

        return true;
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage: java SymbolChecker <filename>");
            return;
        }

        String fileName = args[0];

        if (isBalanced(fileName)) {
            System.out.println("Grouping symbols are balanced.");
        } else {
            System.out.println("Grouping symbols are NOT balanced.");
        }
    }
}
