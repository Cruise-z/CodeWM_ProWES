/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The default initial score. */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for passing a pipe. */
    private static final int POINTS_PER_PIPE = 1;
    
    /**
     * Constructs a new ScoreBoard with the default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipes The list of pipes that the bird has passed
     */
    public void updateScore(java.util.List<Pipe> pipes) {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getXPosition() + pipe.getWidth() < 0) {
                pipe.setPassed();
                score += POINTS_PER_PIPE;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}