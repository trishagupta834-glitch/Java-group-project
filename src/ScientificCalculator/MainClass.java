package ScientificCalculator;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainClass {
    private static final Map<String, Double> variables = new HashMap<>();
    private static final String VARS_FILE = "vars.cfg";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculation();
        HistoryManager historyManager = new HistoryManager();

        loadVariables();

        while (true) {
            System.out.println("\nScientific Calculator Menu:");
            System.out.println("1. Perform Calculation");
            System.out.println("2. View History");
            System.out.println("3. Save History to File");
            System.out.println("4. Set Variable (e.g., x = 30)");
            System.out.println("5. List Variables");
            System.out.println("6. Save Variables to vars.cfg");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 8) {
                saveVariables();
                System.out.println("Goodbye!");
                break;
            }

            switch (choice) {
                case 1:
                    performCalculation(scanner, calc, historyManager);
                    break;
                case 2:
                    historyManager.displayHistory();
                    break;
                case 3:
                    historyManager.saveHistory();
                    System.out.println("History saved to file.");
                    break;
                case 4:
                    setVariable(scanner);
                    break;
                case 5:
                    listVariables();
                    break;
                case 6:
                    saveVariables();
                    System.out.println("Variables saved to vars.cfg");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }

    private static void performCalculation(Scanner scanner, Calculator calc, HistoryManager historyManager) {
        System.out.print("Enter expression (e.g., x + 5, sin(30), 2 ^ 3): ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Empty input.");
            return;
        }

        try {
            double result = evaluateExpression(input, calc);
            System.out.println("Result: " + result);

            String entry = input + " = " + result;
            historyManager.addToHistory(entry);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static double evaluateExpression(String expr, Calculator calc) throws Exception {
        for (Map.Entry<String, Double> var : variables.entrySet()) {
            String key = var.getKey();
            String placeholder = "\\b" + key + "\\b";
            expr = expr.replaceAll(placeholder, String.valueOf(var.getValue()));
        }

        expr = expr.replaceAll("\\s+", "");

        if (expr.startsWith("sin(")) return calc.sine(extractNumber(expr.substring(4)));
        if (expr.startsWith("cos(")) return calc.cosine(extractNumber(expr.substring(4)));
        if (expr.startsWith("tan(")) return calc.tangent(extractNumber(expr.substring(4)));
        if (expr.startsWith("sqrt(")) return calc.squareRoot(extractNumber(expr.substring(5)));
        if (expr.startsWith("log(")) return calc.logarithm(extractNumber(expr.substring(4)));
        if (expr.startsWith("exp(")) return calc.exponential(extractNumber(expr.substring(4)));

        if (expr.contains("+")) return parseBinary(expr, "+", calc::add);
        if (expr.contains("-") && !expr.startsWith("-")) return parseBinary(expr, "-", calc::subtract);
        if (expr.contains("*")) return parseBinary(expr, "*", calc::multiply);
        if (expr.contains("/")) return parseBinary(expr, "/", calc::divide);
        if (expr.contains("^")) return parseBinary(expr, "^", calc::power);

        return Double.parseDouble(expr);
    }

    private static double extractNumber(String s) throws Exception {
        s = s.replace(")", "");
        return Double.parseDouble(s);
    }

    @FunctionalInterface
    interface BinaryOp {
        double apply(double a, double b);
    }

    private static double parseBinary(String expr, String op, BinaryOp operation) throws Exception {
        String[] parts = expr.split("\\" + op, 2);
        if (parts.length != 2) throw new Exception("Invalid expression");
        double a = Double.parseDouble(parts[0]);
        double b = Double.parseDouble(parts[1]);
        return operation.apply(a, b);
    }

    private static void setVariable(Scanner scanner) {
        System.out.print("Enter variable assignment (e.g., x = 3.14): ");
        String input = scanner.nextLine().trim();
        String[] parts = input.split("=", 2);
        if (parts.length != 2) {
            System.out.println("Invalid format. Use: name = value");
            return;
        }
        String name = parts[0].trim();
        try {
            double value = Double.parseDouble(parts[1].trim());
            variables.put(name, value);
            System.out.println(name + " = " + value + " saved.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        }
    }

    private static void listVariables() {
        if (variables.isEmpty()) {
            System.out.println("No variables defined.");
        } else {
            System.out.println("Defined Variables:");
            variables.forEach((k, v) -> System.out.println(" " + k + " = " + v));
        }
    }

    private static void saveVariables() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(VARS_FILE))) {
            for (Map.Entry<String, Double> entry : variables.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving variables: " + e.getMessage());
        }
    }

    private static void loadVariables() {
        java.nio.file.Path path = java.nio.file.Paths.get(VARS_FILE);
        if (!java.nio.file.Files.exists(path)) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(VARS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || !line.contains("=")) continue;
                String[] parts = line.split("=", 2);
                String key = parts[0].trim();
                try {
                    double value = Double.parseDouble(parts[1].trim());
                    variables.put(key, value);
                } catch (NumberFormatException ignored) {}
            }
        } catch (IOException e) {
            System.out.println("Error loading variables: " + e.getMessage());
        }
    }
}