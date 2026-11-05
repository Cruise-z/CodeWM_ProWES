/**
 * Manages the score tracking in the Flappy Bird game.
 * Implements pure scoring rules without side effects.
 */
public class ScoreBoard {
    
    /** The current score of the player */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard object with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called when the bird successfully passes a pipe.
     */
    public void updateScore() {
        score += SCORE_INCREMENT;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}