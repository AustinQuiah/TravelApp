

import java.io.*;


public class FileHandler {
    private static final String FILE_PATH = "travel_cost.txt";

    public static void saveToFile(String data) {
        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            writer.write(data + "\n");
        } catch (IOException e) {
            System.out.println("Error saving travel data: " + e.getMessage());
        }
    }
    public static void clearLog() {
    try (FileWriter writer = new FileWriter("travel_cost.txt")) {
        writer.write(""); 
    } catch (IOException e) {
        System.out.println("Error clearing file.");
    }
}


  public static String loadExpenses() {
    StringBuilder expenses = new StringBuilder();
    try (BufferedReader reader = new BufferedReader(new FileReader("travel_cost.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            expenses.append(line).append("\n"); 
        }
    } catch (IOException e) {
        return "Error reading travel data.";
    }
    return expenses.toString();
}


  
}
