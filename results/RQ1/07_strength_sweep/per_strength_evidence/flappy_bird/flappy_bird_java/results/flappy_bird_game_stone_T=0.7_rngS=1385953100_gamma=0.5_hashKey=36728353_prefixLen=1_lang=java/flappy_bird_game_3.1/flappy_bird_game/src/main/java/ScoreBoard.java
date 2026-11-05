/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The initial score value. */
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Creates a new ScoreBoard instance with initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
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
        return score;
    }
    
    /**
     * Resets the score to initial value.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}