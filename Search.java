import java.io.*;
import java.util.Scanner;

public class Search {
    public static void main(String[] args) {
        // should be two arguments, need both a word and a file
        if (args.length != 2) {
            System.out.println("Usage: java Search <word> <file>");
            return;
        }

        // ignores cases 
        String word = args[0].toLowerCase();
        File file = new File(args[1]);

        try (Scanner s = new Scanner(file)) {
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.toLowerCase().contains(word)) {
                    System.out.println(line);
                }
            }
        } catch (FileNotFoundException e) {
            // file missing or can't be opened
            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}