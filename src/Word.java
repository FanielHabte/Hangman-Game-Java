import java.util.ArrayList;
import java.util.Random;

public class Word {
    ArrayList<String> wordsList;

    Word (ArrayList<String> wordsList) {
        this.wordsList = wordsList;
    }

    String getRandomWord() {
        return wordsList.get(getRandomIndex());
    }

    private int getRandomIndex () {
        Random random = new Random();
        return random.nextInt(0, wordsList.size());
    }
}
