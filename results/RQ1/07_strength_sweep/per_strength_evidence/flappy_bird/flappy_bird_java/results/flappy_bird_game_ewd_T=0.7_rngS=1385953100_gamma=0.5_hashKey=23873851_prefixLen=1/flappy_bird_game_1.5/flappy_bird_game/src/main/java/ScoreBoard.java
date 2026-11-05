/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It implements pure rule logic for updating and retrieving the score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructor to initialize the scoreboard with default values.
     */
    public ScoreBoard() {
        this(DEFAULT_SCORE);
    }
    
    /**
     * Constructor to initialize the scoreboard with a custom initial score.
     *
     * @param initialScore Initial score value
     */
    public ScoreBoard(int initialScore) {
        this.score = initialScore;
    }
    
    /**
     * Update the score when the bird passes a pipe.
     * Increases the score by 1.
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
}