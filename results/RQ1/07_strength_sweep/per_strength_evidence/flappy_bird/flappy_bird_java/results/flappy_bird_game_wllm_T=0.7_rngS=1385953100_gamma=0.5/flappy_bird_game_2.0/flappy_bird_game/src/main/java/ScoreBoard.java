/**
 * ScoreBoard class handles scoring in the Flappy Bird game.
 * It implements pure rules for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with default score
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird passes a pipe
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Get the current score
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to default value
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}