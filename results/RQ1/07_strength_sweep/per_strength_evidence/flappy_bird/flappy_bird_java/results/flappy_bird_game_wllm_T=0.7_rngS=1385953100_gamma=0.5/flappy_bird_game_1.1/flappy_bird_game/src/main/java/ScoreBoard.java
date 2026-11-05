/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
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
     * This method increases the score by 1 each time a pipe is successfully passed.
     */
    public void updateScore() {
        score++;
    }
    
    /**
     * Get the current score.
     *
     * @return The current score of the player
     */
    public int getScore() {
        return score;
    }
}