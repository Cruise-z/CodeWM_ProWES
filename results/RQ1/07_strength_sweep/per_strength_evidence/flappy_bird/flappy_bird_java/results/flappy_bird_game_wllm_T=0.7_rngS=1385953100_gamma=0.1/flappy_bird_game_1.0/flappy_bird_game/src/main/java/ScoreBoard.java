/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score based on successful pipe passes.
 */
public class ScoreBoard {
    /** Current score of the player */
    private int score;
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird successfully passes a pipe.
     * This method increments the score by one.
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}