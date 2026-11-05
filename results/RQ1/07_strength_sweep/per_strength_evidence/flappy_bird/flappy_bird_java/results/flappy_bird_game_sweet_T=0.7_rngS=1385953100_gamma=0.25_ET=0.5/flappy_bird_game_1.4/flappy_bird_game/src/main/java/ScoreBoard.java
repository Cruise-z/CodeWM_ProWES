/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Current score of the game */
    private int score;
    
    /**
     * Constructs a new ScoreBoard with initial score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called each time the bird successfully passes a pipe.
     */
    public void updateScore() {
        score++;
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
     * Resets the score to 0.
     */
    public void resetScore() {
        this.score = 0;
    }
}