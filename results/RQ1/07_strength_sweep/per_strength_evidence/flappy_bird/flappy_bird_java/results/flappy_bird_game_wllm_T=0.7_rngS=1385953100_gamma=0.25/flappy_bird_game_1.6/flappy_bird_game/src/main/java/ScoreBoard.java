/**
 * ScoreBoard class handles scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score during gameplay.
 */
public class ScoreBoard {
    /** Default initial score value */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /** Default increment value for score */
    private static final int DEFAULT_SCORE_INCREMENT = 1;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
    }

    /**
     * Update the score when the bird successfully passes through a pipe.
     * This method increments the score by a fixed amount.
     */
    public void updateScore() {
        score += DEFAULT_SCORE_INCREMENT;
    }

    /**
     * Get the current score of the player.
     *
     * @return The current score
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