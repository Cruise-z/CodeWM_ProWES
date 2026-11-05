/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring rules without any environment dependencies.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Creates a new scoreboard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @return the updated score
     */
    public int updateScore() {
        score += PIPE_PASS_INCREMENT;
        return score;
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
        score = 0;
    }
}