/**
 * ScoreBoard class manages the scoring system in the Flappy Bird game.
 * It implements pure rule logic for updating and retrieving the current score.
 */
public class ScoreBoard {
    
    /** Default initial score value */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with a default score.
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
     * Gets the current score of the player.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}