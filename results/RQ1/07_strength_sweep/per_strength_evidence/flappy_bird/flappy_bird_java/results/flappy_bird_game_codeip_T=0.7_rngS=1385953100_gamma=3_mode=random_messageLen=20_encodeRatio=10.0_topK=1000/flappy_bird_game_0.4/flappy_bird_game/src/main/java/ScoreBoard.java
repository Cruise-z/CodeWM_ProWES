/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructor initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe the pipe that was passed
     * @return the updated score
     */
    public int updateScore(Pipe pipe) {
        // Only increment score if pipe hasn't been passed yet
        if (!pipe.isPassed()) {
            score++;
            pipe.setPassed();
        }
        
        return score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to default value.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}