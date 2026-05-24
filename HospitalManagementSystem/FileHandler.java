import java.io.*;
import java.util.*;

// ============================================================
//  FILE HANDLING: Save and load data to/from .txt files
// ============================================================
public class FileHandler {

    // Save any list of objects to a file (each object on one line via toString)
    public static <T> void saveToFile(String filename, List<T> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (T item : list) {
                pw.println(item.toString());
            }
            System.out.println("[FILE] Saved " + list.size() + " records to " + filename);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save to " + filename + ": " + e.getMessage());
        }
    }

    // Load all lines from a file
    public static List<String> loadFromFile(String filename) {
        List<String> lines = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("[FILE] No existing file found: " + filename + " (starting fresh)");
            return lines;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) lines.add(line.trim());
            }
            System.out.println("[FILE] Loaded " + lines.size() + " records from " + filename);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not read " + filename + ": " + e.getMessage());
        }
        return lines;
    }

    // Append a single record to file
    public static void appendToFile(String filename, String data) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename, true))) {
            pw.println(data);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not append to " + filename + ": " + e.getMessage());
        }
    }

    // Check if a file exists
    public static boolean fileExists(String filename) {
        return new File(filename).exists();
    }

    // Delete a file (used for reset)
    public static void deleteFile(String filename) {
        File f = new File(filename);
        if (f.exists() && f.delete()) {
            System.out.println("[FILE] Deleted: " + filename);
        }
    }
}
