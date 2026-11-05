/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** The current score of the game. */
    private int score;
    
    /** The increment value added to the score for each pipe passed. */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard object with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * Increments the score by a fixed amount.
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