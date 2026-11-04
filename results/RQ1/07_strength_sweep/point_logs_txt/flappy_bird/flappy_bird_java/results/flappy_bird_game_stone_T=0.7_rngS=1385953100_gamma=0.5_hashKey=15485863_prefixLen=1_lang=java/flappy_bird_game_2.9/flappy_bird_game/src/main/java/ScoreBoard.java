/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any UI or environment dependencies.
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
     * Updates the score when the bird passes through a pipe.
     * 
     * @param bird The bird object that passed through the pipe
     * @param pipe The pipe that was passed through
     */
    public void updateScore(Bird bird, Pipe pipe) {
        // Simple scoring rule: increase score by 1 when bird passes a pipe
        // This assumes the bird has already passed the pipe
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}