/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It implements pure rule logic for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** Default initial score value */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;

    /**
     * Constructor initializes the scoreboard with a default score of zero.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Update the score when the bird successfully passes through a pipe.
     * This method increments the score by one point.
     */
    public void updateScore() {
        this.score++;
    }

    /**
     * Get the current score of the player.
     *
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Reset the score to zero.
     * This is typically called when starting a new game.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}