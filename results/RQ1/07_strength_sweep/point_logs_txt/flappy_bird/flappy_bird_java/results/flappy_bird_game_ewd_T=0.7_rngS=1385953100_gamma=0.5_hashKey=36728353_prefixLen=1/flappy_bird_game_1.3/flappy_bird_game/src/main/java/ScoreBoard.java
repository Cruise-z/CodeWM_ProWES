/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It implements pure rule logic for updating and retrieving the current score.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * Increments the score by one.
     */
    public void updateScore() {
        score++;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}