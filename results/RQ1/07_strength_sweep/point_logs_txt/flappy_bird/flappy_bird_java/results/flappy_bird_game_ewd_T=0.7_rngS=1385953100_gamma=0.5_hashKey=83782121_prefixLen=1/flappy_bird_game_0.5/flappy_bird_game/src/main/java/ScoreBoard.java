/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;
    
    /**
     * Creates a new scoreboard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when a pipe is passed.
     * 
     * @param pipes the list of pipes to check for passed pipes
     * @return the updated score
     */
    public int updateScore(java.util.List<Pipe> pipes) {
        // Iterate through all pipes to check if any have been passed
        for (Pipe pipe : pipes) {
            // If the pipe hasn't been passed yet and the bird has moved past it
            if (!pipe.isPassed() && pipe.getXPosition() + pipe.getWidth() < 50) {
                // Mark the pipe as passed
                pipe.markAsPassed();
                // Increment the score
                score += PIPE_PASS_INCREMENT;
            }
        }
        
        return score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}