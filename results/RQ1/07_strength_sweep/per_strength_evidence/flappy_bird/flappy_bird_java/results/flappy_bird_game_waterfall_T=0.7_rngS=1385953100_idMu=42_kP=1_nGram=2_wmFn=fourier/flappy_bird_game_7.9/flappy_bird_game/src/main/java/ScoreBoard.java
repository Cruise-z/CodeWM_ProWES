/**
 * ScoreBoard class manages the scoring system in the Flappy Bird game.
 * It implements pure scoring rules without any environment dependencies.
 */
public class ScoreBoard {
    
    /** Default initial score value */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipes the array of pipes to check for passed pipes
     * @return the updated score
     */
    public int updateScore(Pipe[] pipes) {
        // Iterate through all pipes to check if any have been passed
        for (Pipe pipe : pipes) {
            // If the bird has passed this pipe and it's not already counted
            if (pipe.isPassed() == false) {
                // Increment score
                this.score++;
                // Mark pipe as passed to avoid double counting
                pipe.markAsPassed();
            }
        }
        
        return this.score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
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