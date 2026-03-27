public class Hangman {
    static int numberOfWrongGuesses = 0;
    boolean playerWon;

    Hangman () {
        this.playerWon = false;
    }


    int getNumberOfWrongGuesses () {
        return numberOfWrongGuesses;
    }

    boolean isAlive () {
        return numberOfWrongGuesses <= 6;
    }

    void incrementNumberOfGuesses() {
        numberOfWrongGuesses++;
    }

    void displayHangman() {
        if (numberOfWrongGuesses == 0) {
            System.out.println(""" 
             +---+
             |   |
                 |
                 |
                 |
                 |
            =========""");
        } else if (numberOfWrongGuesses == 1) {
            System.out.println (""" 
            +---+
            |   |
            O   |
                |
                |
                |
            =========""");
        } else if (numberOfWrongGuesses == 2) {
            System.out.println(""" 
             +---+
             |   |
             O   |
            /|   |
                 |
                 |
            =========""");
        } else if (numberOfWrongGuesses == 3) {
            System.out.println(""" 
             +---+
             |   |
             O   |
            /|\\ |
                 |
                 |
            =========""");
        } else if (numberOfWrongGuesses == 4) {
            System.out.println(""" 
             +---+
             |   |
             O   |
            /|\\ |
            /    |
                 |
            =========""");
        } else if (numberOfWrongGuesses == 5) {
            System.out.println( """ 
             +---+
             |   |
             O   |
            /|\\ |
            / \\ |
                 |
            =========""");
        }
    }

}
