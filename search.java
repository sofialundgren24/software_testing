import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class search {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            if (parts.length == 3 && parts[0].equals("search")) {
                String pattern = parts[1];
                String fileName = parts[2];

                Files.lines(Paths.get(fileName))
                     .filter(line -> line.contains(pattern))
                     .forEach(System.out::println);
            }
        }
    }
}