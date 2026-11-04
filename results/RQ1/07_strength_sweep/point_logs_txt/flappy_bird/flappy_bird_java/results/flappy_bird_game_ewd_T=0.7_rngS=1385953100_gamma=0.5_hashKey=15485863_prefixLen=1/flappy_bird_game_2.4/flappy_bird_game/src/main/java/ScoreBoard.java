/**
 * Manages the score in the Flappy Bird game.
 * Implements pure rule logic for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor to initialize the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird passes a pipe.
     * Increments the score by 1.
     */
    public void updateScore() {
        score++;
    }
    
    /**
     * Get the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}