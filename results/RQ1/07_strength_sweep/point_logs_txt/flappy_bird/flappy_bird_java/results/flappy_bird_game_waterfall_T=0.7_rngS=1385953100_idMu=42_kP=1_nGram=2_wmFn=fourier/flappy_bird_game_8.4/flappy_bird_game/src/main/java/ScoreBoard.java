/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It implements pure rule logic without any environment dependencies.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param passed true if the bird has passed a pipe, false otherwise
     * @return updated score
     */
    public int updateScore(boolean passed) {
        if (passed) {
            this.score++;
        }
        return this.score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}