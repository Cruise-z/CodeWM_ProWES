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
     * Updates the score when the bird successfully passes through a pipe.
     * This method increments the score by one point.
     */
    public void updateScore() {
        score++;
    }
    
    /**
     * Gets the current score of the player.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     * This method is typically called when starting a new game.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}