import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class SearchFile {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: search <pattern> <file>");
            System.exit(2);
        }

        String pattern = args[0]; // not used yet
        Path file = Path.of(args[1]);

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(pattern)) {
                    System.out.println(line);
                }
            }
        } catch (NoSuchFileException e) {
            System.err.println("search: file not found: " + file);
            System.exit(1);
        } catch (IOException e) {
            System.err.println("search: could not read " + file + ": " + e.getMessage());
            System.exit(1);
        }
    }
}
