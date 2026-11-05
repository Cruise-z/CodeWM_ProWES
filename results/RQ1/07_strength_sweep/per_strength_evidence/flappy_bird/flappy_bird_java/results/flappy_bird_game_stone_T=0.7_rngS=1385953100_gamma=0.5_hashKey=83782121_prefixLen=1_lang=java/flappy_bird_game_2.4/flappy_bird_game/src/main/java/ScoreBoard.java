/**
 * Manages the score tracking in the Flappy Bird game.
 * Implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    /** The current score of the game. */
    private int score;
    
    /** The default initial score. */
    private static final int DEFAULT_SCORE = 0;

    /**
     * Creates a new ScoreBoard instance with the default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on the game state.
     * Currently, this implementation increments the score when a pipe is passed.
     * 
     * @param passedPipe True if a pipe has been passed, false otherwise
     */
    public void updateScore(boolean passedPipe) {
        if (passedPipe) {
            score++;
        }
    }

    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = DEFAULT_SCORE;
    }
}