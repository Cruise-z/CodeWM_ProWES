/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring logic without any UI dependencies.
 */
public class ScoreBoard {
    /** The current score of the player */
    private int score;
    
    /** The increment amount for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard object with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called whenever the bird successfully passes a pipe.
     */
    public void updateScore() {
        score += PIPE_PASS_INCREMENT;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}