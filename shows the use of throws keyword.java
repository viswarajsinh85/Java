 
    import java.io.IOException;

public class prac6_4{

    public static void main(String[] args) {
        try {
            readFile("nonexistent.txt");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void readFile(String filename) throws IOException {
        // Code to read from a file, potentially throwing an IOException
        throw new IOException("Simulated file reading error"); // Simulating an exception for demonstration
    }
}


