import java.io.*;
import java.util.Scanner;

public class Search {
    public static void main(String[] args) throws IOException {
        String word = args[0];
        File file = new File(args[1]);

        try (Scanner s = new Scanner(file)) {

            while (s.hasNextLine()) {
                String line = s.nextLine();

                if (line.contains(word)) {
                    System.out.println(line);
                }
            }
        }
    }
}