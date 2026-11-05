/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It implements pure rule logic for updating and managing the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the scoreboard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird passes a pipe.
     * This method should be called when the bird successfully passes through a pipe.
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
     * This method is typically called when starting a new game.
     */
    public void resetScore() {
        score = DEFAULT_SCORE;
    }
}