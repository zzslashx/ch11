
public class WordleGame {
    private String secret;
    private int guessesLeft;
    private boolean solved;
    public static void main(String[] args) {}
    // Constructor
    public WordleGame(String secret) {
        this.secret = secret;
        guessesLeft = 6;
        solved = false;
    }

    // Accessors
    public int getGuessesLeft() {
        return guessesLeft;
    }

    public boolean isSolved() {
        return solved;
    }

    public boolean isOver() {
        return solved || guessesLeft == 0;
    }

    // Make a guess
    public String guess(String word) {
        if (isOver()) {
            return "GAME OVER";
        }

        String pattern = "";

        for (int i = 0; i < 5; i++) {
            String letter = word.substring(i, i + 1);

            if (letter.equals(secret.substring(i, i + 1))) {
                pattern += "G";
            } else if (secret.indexOf(letter) != -1) {
                pattern += "Y";
            } else {
                pattern += "-";
            }
        }

        guessesLeft--;

        if (word.equals(secret)) {
            solved = true;
        }

        return pattern;
    }
}
