/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment value for each pipe passed. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Creates a new ScoreBoard instance with initial score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipes The list of pipes to check for passed pipes
     */
    public void updateScore(java.util.List<Pipe> pipes) {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getXPosition() < 0) {
                this.score += SCORE_INCREMENT;
                pipe.markAsPassed();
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