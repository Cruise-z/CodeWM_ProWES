/**
 * ScoreBoard class handles the scoring mechanism in the Flappy Bird game.
 * It implements pure rule logic for updating and managing the player's score.
 */
public class ScoreBoard {
    
    /** Default initial score value */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called whenever a pipe is successfully passed.
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Gets the current score of the player.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     * This method is typically called when starting a new game.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}