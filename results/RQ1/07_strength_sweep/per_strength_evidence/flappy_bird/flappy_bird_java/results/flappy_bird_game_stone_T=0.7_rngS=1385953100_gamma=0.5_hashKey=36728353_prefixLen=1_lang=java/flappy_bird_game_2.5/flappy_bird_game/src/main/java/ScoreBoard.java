/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The initial score value. */
    private static final int INITIAL_SCORE = 0;
    
    /** The points awarded for passing a pipe. */
    private static final int POINTS_PER_PIPE = 1;
    
    /**
     * Creates a new ScoreBoard instance with initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipes The list of pipes to check for passed pipes
     */
    public void updateScore(java.util.List<Pipe> pipes) {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getXPosition() < 0) {
                pipe.markAsPassed();
                score += POINTS_PER_PIPE;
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
     * Resets the score to initial value.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}