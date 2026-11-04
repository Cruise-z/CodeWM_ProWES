/**
 * Manages the score tracking in the Flappy Bird game.
 * Implements pure scoring rules without side effects.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The increment value for each passed pipe */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard instance with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param passed Whether the bird has passed a pipe
     */
    public void updateScore(boolean passed) {
        if (passed) {
            score += SCORE_INCREMENT;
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
}