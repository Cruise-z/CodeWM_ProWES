/**
 * Manages the score tracking in the Flappy Bird game.
 * Implements pure scoring rules without side effects.
 */
public class ScoreBoard {
    
    /** The current score of the player */
    private int score;
    
    /** The increment value for each passed pipe */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @return the updated score
     */
    public int updateScore() {
        score += SCORE_INCREMENT;
        return score;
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
        score = 0;
    }
}