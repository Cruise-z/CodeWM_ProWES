/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure rule logic for updating and tracking the score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructs a new ScoreBoard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * This method should be called when the bird successfully passes through a pipe.
     */
    public void updateScore() {
        score++;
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
     * This method is typically called when starting a new game.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}