/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It implements pure rule logic for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    /** Points awarded for passing through a pipe */
    private static final int POINTS_PER_PIPE = 1;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method adds points to the current score.
     */
    public void updateScore() {
        score += POINTS_PER_PIPE;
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
     * Resets the score to the default value.
     */
    public void reset() {
        this.score = DEFAULT_SCORE;
    }
}