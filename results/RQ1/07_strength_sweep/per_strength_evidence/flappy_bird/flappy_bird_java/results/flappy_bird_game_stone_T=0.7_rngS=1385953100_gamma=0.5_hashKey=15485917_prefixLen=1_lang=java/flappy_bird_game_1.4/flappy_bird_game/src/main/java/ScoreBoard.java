/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment applied to the score when passing a pipe. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param passedPipe true if the bird has passed a pipe, false otherwise
     */
    public void updateScore(boolean passedPipe) {
        if (passedPipe) {
            score += SCORE_INCREMENT;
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