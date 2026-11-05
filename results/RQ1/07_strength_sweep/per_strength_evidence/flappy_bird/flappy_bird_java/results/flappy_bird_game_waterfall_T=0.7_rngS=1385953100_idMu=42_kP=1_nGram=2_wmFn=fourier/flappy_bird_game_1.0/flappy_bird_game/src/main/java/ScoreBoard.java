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
     * Constructor initializes the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called when the bird successfully passes a pipe.
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Gets the current score of the player.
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