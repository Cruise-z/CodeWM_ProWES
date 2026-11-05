/**
 * ScoreBoard class manages the scoring system in the Flappy Bird game.
 * It handles updating and retrieving the current score.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructor initializes the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * This method should be called whenever a pipe is successfully passed.
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}