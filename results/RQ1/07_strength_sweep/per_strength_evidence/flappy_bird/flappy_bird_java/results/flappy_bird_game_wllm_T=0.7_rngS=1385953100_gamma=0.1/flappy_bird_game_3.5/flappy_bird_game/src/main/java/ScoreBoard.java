/**
 * ScoreBoard class handles the scoring mechanism in the Flappy Bird game.
 * This class implements pure rules for updating and managing the score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird passes through a pipe.
     * This method increments the score by 1.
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
        score = DEFAULT_SCORE;
    }
}