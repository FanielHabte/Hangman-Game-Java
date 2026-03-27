import java.util.Scanner;

public class Main {
    static String randomWord;
    static String placeHolder;

    public static void main(String[] args) {
        WordCatalog wordsCatalog = new WordCatalog("src/hangmanwords.txt");
        Word word = new Word(wordsCatalog.getListOfWords());
        Hangman player = new Hangman();

        System.out.println("********** Java Hangman **********");

        randomWord = word.getRandomWord();
        placeHolder = createPlaceHolder(randomWord, "");
        while (player.isAlive()) {
            System.out.print("\nWord: ");
            System.out.println(placeHolder);
            playRound(player, askPlayerInput());
        }
        System.out.println("Game Over! You have " + player.getNumberOfWrongGuesses()  + " left.");
        System.out.println("FYI: the word was -> " + randomWord);
        ;
    }

    static String createPlaceHolder(String word, String placeHolder) {
        for (int i = 0; i < word.length(); i++) {
            placeHolder += "_";
        }
        return placeHolder;
    }

    static void playRound(Hangman player, char userLetter) {
        Letter letter = new Letter(randomWord, userLetter);
        if (letter.isPresent()) {
            placeHolder = letter.setCharAtIndex(letter.inIndex(),placeHolder);
            System.out.println("\nCorrect guess!");
        }
        else {
            player.incrementNumberOfGuesses();
        }
        player.displayHangman();
    }

    static Character askPlayerInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Guess Word: ");
        return scanner.next().charAt(0);
    }

}