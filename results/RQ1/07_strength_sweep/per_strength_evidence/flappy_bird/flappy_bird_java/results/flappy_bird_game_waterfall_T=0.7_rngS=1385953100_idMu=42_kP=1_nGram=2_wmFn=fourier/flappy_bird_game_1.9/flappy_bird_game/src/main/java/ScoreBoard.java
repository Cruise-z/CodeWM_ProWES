/**
 * ScoreBoard class handles the scoring mechanism in the Flappy Bird game.
 * It implements pure rule logic for updating and managing the player's score.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with a default score.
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
            this.score++;
            pipe.setPassed(true);
        }
        
        return this.score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}