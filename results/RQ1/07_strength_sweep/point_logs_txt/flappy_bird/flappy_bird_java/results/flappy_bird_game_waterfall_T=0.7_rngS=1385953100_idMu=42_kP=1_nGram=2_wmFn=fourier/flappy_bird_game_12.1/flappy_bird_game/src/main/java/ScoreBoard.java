/**
 * ScoreBoard class manages the scoring system in the Flappy Bird game.
 * It handles updating and retrieving the current score based on game events.
 */
public class ScoreBoard {
    
    /** Default initial score value */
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
     * Updates the score when the bird passes through a pipe
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Gets the current score
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}