/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any side effects.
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
     * @param pipe The pipe that was passed
     * @return the updated score
     */
    public int updateScore(Pipe pipe) {
        // Only increment score if the pipe hasn't been passed yet
        if (!pipe.isPassed()) {
            pipe.setPassed();
            score++;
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
}