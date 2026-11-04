/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It implements pure rule logic for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird passes a pipe.
     * This method increments the score by 1.
     */
    public void updateScore() {
        score++;
    }
    
    /**
     * Get the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        score = DEFAULT_SCORE;
    }
}