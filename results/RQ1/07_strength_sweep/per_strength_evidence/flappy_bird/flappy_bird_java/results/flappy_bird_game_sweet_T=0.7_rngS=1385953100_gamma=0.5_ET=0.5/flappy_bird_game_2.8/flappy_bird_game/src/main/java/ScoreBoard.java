/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any dependencies on UI or environment.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard object with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * This method is called when the bird successfully passes through a pipe.
     * 
     * @param pipes list of pipes to check which ones have been passed
     */
    public void updateScore(java.util.List<Pipe> pipes) {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getXPosition() + Pipe.getPipeWidth() < 50) {
                // Bird has passed this pipe
                pipe.markAsPassed();
                score += PIPE_PASS_INCREMENT;
            }
        }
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