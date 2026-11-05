/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score based on successful pipe passes.
 */
public class ScoreBoard {
    /** The current score of the player */
    private int score;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird successfully passes a pipe.
     * This method should be called when a pipe is passed.
     */
    public void updateScore() {
        this.score++;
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
     * This is typically called when starting a new game.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}