/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It implements pure rule logic for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the scoreboard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird passes a pipe.
     * This method should be called whenever a pipe is successfully passed.
     */
    public void updateScore() {
        score++;
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}