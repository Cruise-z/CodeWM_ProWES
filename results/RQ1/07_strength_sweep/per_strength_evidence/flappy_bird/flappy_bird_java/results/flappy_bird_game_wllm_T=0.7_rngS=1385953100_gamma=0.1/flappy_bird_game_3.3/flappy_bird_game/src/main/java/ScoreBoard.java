/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * This class implements pure rules for updating and managing the score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    /** Default points awarded for passing a pipe */
    private static final int DEFAULT_POINTS_PER_PIPE = 1;
    
    /** Current score of the game */
    private int score;
    /** Points awarded per pipe passed */
    private final int pointsPerPipe;
    
    /**
     * Constructor for ScoreBoard class with default values.
     */
    public ScoreBoard() {
        this(DEFAULT_INITIAL_SCORE, DEFAULT_POINTS_PER_PIPE);
    }
    
    /**
     * Constructor for ScoreBoard class with custom parameters.
     * 
     * @param initialScore Initial score value
     * @param pointsPerPipe Points awarded for each pipe passed
     */
    public ScoreBoard(int initialScore, int pointsPerPipe) {
        this.score = initialScore;
        this.pointsPerPipe = pointsPerPipe;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @return Current score after update
     */
    public int updateScore() {
        score += pointsPerPipe;
        return score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = DEFAULT_INITIAL_SCORE;
    }
}