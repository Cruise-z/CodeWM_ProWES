/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * Increases the score by 1.
     */
    public void updateScore() {
        score++;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = DEFAULT_SCORE;
    }
}