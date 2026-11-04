/**
 * ScoreBoard class manages the scoring system in the Flappy Bird game.
 * It implements pure scoring rules without any UI or environment dependencies.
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
     * Updates the score when the bird passes through a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return updated score after passing a pipe
     */
    public int updateScore(Bird bird, Pipe pipe) {
        // Check if the bird has passed the pipe and the pipe hasn't been counted yet
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            // Increment score when bird passes a pipe
            this.score++;
            
            // Mark pipe as passed to avoid counting it again
            pipe.setPassed();
        }
        
        return this.score;
    }
    
    /**
     * Gets the current score of the player.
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