public class Letter {
    private final String word;
    private final char letter;
    StringBuilder stringBuilderObj;

    Letter (String word, Character letter) {
        this.letter = letter;
        this.word = word;
    }

    boolean isPresent () {
        StringBuilder stringBuilder = new StringBuilder(this.word);
        return stringBuilder.indexOf("" + this.letter) >= 0;
    }

    int inIndex () {
        return this.word.indexOf(this.letter);
    }

    String setCharAtIndex (int letterIndex, String word) {
        StringBuilder stringBuilder = new StringBuilder(word);
        stringBuilder.setCharAt(letterIndex, this.letter);
        return stringBuilder.toString();
    }

}
