/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * This class implements pure rules for updating and managing the score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructor for ScoreBoard class with default initial score.
     */
    public ScoreBoard() {
        this(DEFAULT_INITIAL_SCORE);
    }
    
    /**
     * Constructor for ScoreBoard class with custom initial score.
     * 
     * @param initialScore Initial score to set
     */
    public ScoreBoard(int initialScore) {
        this.score = initialScore;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @return current score after update
     */
    public int updateScore() {
        score++;
        return score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = 0;
    }
}