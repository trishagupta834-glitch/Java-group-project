package ScientificCalculator;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    private final List<String> history = new ArrayList<>();
    private final String fileName = "history.txt";
    private final Path filePath;

    public HistoryManager() {
        filePath = Paths.get(fileName);
        try {
            if (!Files.exists(filePath)) {
                Files.createFile(filePath);
            }
            loadHistory();
        } catch (IOException e) {
            System.out.println("Error initializing history file: " + e.getMessage());
        }
    }

    public void addToHistory(String entry) {
        if (entry == null || entry.trim().isEmpty()) {
            return;
        }
        history.add(entry.trim());
        appendToFile(entry.trim());
    }

    private void appendToFile(String entry) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(entry);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error appending to history file: " + e.getMessage());
        }
    }

    public void saveHistory() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String entry : history) {
                writer.write(entry);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving history to file: " + e.getMessage());
        }
    }

    public void loadHistory() {
        history.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    history.add(trimmed);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading history from file: " + e.getMessage());
        }
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("No history available.");
            return;
        }
        System.out.println("Calculation History (" + history.size() + " entries):");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
        System.out.println("--------------------------------------------------");
    }

    public List<String> getHistory() {
        return new ArrayList<>(history);
    }

    public void clearHistory() {
        history.clear();
        try {
            Files.write(filePath, new byte[0]);
            System.out.println("History cleared.");
        } catch (IOException e) {
            System.out.println("Error clearing history file: " + e.getMessage());
        }
    }

    public int getHistoryCount() {
        return history.size();
    }
}