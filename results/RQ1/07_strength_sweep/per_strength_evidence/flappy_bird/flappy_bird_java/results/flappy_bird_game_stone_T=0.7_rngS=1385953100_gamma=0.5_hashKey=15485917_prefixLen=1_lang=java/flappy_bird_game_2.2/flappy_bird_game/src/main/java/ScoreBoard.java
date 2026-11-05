/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring logic without any UI dependencies.
 */
public class ScoreBoard {
    /** The current score of the player */
    private int score;
    
    /** The increment value added to the score for each pipe passed */
    private static final int SCORE_INCREMENT = 1;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructs a new ScoreBoard object with default initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called whenever the bird successfully passes a pipe.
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

    /**
     * Resets the score to the initial value.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}