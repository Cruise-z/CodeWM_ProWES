/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The initial score value. */
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructs a new ScoreBoard object with initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param pipes The array of pipes to check for scoring
     * @param bird The bird object to check against pipes
     */
    public void updateScore(Pipe[] pipes, Bird bird) {
        // Get bird x position for comparison
        double birdX = 100; // Fixed x position for simplicity
        
        for (Pipe pipe : pipes) {
            // Check if the pipe hasn't been scored yet
            if (!pipe.isScored()) {
                // Check if the bird has passed the pipe
                if (birdX > pipe.getXPosition() + pipe.getWidth()) {
                    // Increment score and mark pipe as scored
                    score++;
                    pipe.setScored();
                }
            }
        }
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
     * Resets the score to initial value.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}