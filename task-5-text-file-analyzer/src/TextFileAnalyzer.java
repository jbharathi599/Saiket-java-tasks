import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * TextFileAnalyzer.java
 * Reads a text file and has the methods to count lines, words and characters
 * and to search for a word.
 */
public class TextFileAnalyzer {

    private final String fileName;
    private final List<String> lines = new ArrayList<>();

    public TextFileAnalyzer(String fileName) {
        this.fileName = fileName;
    }

    /**
     * Reads the whole file and stores every line in the list.
     * @throws IOException if the file is missing or cannot be read
     */
    public void loadFile() throws IOException {
        lines.clear(); // remove the lines of any earlier file

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
    }

    public String getFileName() {
        return fileName;
    }

    public int countLines() {
        return lines.size();
    }

    public int countWords() {
        int count = 0;
        for (String line : lines) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                count += trimmed.split("\\s+").length;
            }
        }
        return count;
    }

    /** Counts all characters, including spaces (line breaks are not counted). */
    public int countCharacters() {
        int count = 0;
        for (String line : lines) {
            count += line.length();
        }
        return count;
    }

    /** Counts only the characters that are not spaces, tabs, etc. */
    public int countCharactersWithoutSpaces() {
        int count = 0;
        for (String line : lines) {
            count += line.replaceAll("\\s", "").length();
        }
        return count;
    }

    /**
     * Searches for a word (ignoring upper/lower case) and returns the
     * line numbers where it was found. A line that has the word twice
     * is added twice, so the size of the list is the total count.
     */
    public List<Integer> searchWord(String word) {
        List<Integer> foundLines = new ArrayList<>();
        String target = word.trim().toLowerCase();

        if (target.isEmpty()) {
            return foundLines;
        }

        for (int i = 0; i < lines.size(); i++) {
            // split the line into words, ignoring punctuation
            String[] words = lines.get(i).toLowerCase().split("\\W+");
            for (String w : words) {
                if (w.equals(target)) {
                    foundLines.add(i + 1); // line numbers start from 1
                }
            }
        }
        return foundLines;
    }

    /** Returns the text of a line (line numbers start from 1). */
    public String getLine(int lineNumber) {
        return lines.get(lineNumber - 1);
    }
}
