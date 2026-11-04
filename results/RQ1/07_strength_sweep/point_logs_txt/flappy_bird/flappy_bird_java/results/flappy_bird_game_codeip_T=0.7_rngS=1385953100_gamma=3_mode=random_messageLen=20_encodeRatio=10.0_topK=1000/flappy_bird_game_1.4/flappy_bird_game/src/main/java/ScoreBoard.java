/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It tracks and updates the player's score based on passed pipes.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int INITIAL_SCORE = 0;
    
    /** Score value */
    private int score;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * This method should be called when the bird successfully passes a pipe.
     */
    public void updateScore() {
        score++;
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