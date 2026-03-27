import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class WordCatalog {
    private final ArrayList<String> gameWordsList = new ArrayList<>();
    private final String filePath;

    WordCatalog (String filePath) {
        this.filePath = filePath;
    }

    ArrayList<String> getListOfWords() {
        try (BufferedReader reader = new BufferedReader (new FileReader(this.filePath)))  {
            String line;
            while ((line = reader.readLine()) != null) {
                gameWordsList.add(line);
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
        catch (IOException e) {
            System.out.println("Something went wrong");
        }
        return gameWordsList;
    }

}
