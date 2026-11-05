/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score based on successful pipe passes.
 */
public class ScoreBoard {
    
    /** The current score of the player */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard object with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird successfully passes through a pipe.
     */
    public void updateScore() {
        this.score += SCORE_INCREMENT;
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