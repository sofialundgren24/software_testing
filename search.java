import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Search {
    public static void main(String[] args) throws IOException {
        System.out.print("Enter command in format search word filename");
        Scanner sc = new Scanner(System.in);

        try {

            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().trim().split("\\s+");
                if (parts.length == 3 && parts[0].equals("search")) { // Check if the inout matches the expected format
                                                                      // before extracting pattern/filename
                    String pattern = parts[1];
                    String fileName = parts[2];

                    Files.lines(Paths.get(fileName))
                            .filter(line -> line.contains(pattern))
                            .forEach(System.out::println);
                } else {
                    System.out.print("Wrong input format");
                    sc.close();

                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("File was not found", e);
            e.printStackTrace();
            sc.close();
            System.exit(2);
        }

        sc.close();
    }

}