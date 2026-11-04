/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score during gameplay.
 */
public class ScoreBoard {
    /** Default initial score value */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /** Default increment value for each passed pipe */
    private static final int DEFAULT_SCORE_INCREMENT = 1;

    /**
     * Constructor initializes the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
    }

    /**
     * Update the score when the bird successfully passes a pipe.
     * This method increments the score by a predefined amount.
     */
    public void updateScore() {
        score += DEFAULT_SCORE_INCREMENT;
    }

    /**
     * Get the current score of the player.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Reset the score to zero.
     * This is typically called when starting a new game.
     */
    public void resetScore() {
        score = DEFAULT_INITIAL_SCORE;
    }
}