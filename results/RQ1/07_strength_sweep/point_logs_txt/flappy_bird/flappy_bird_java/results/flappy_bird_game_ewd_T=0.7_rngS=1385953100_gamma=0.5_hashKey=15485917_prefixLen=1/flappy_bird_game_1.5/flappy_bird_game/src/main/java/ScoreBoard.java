/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment value for each pipe passed. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Creates a new ScoreBoard instance with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param pipes the array of pipes to check for passed pipes
     * @return the updated score
     */
    public int updateScore(Pipe[] pipes) {
        // Iterate through all pipes to check if any have been passed
        for (Pipe pipe : pipes) {
            if (!pipe.isPassedBird() && pipe.getXPosition() + Pipe.getPipeWidth() < 0) {
                // Bird has passed this pipe, increment the score
                this.score += SCORE_INCREMENT;
                pipe.setPassedBird(true);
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
        this.score = 0;
    }
}