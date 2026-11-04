/**
 * ScoreBoard class handles score updates in the Flappy Bird game.
 * It implements pure rules for updating and managing the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;

    /**
     * Constructor initializes the score board with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Update the score when the bird passes a pipe.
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
        this.score = DEFAULT_SCORE;
    }
}