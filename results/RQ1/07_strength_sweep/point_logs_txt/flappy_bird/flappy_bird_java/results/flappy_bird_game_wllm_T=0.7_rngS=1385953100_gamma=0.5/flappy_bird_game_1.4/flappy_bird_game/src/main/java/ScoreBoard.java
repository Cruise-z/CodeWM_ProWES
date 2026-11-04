/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It implements pure rule logic for updating and retrieving the score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructor initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * This method should be called whenever a pipe is successfully passed.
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