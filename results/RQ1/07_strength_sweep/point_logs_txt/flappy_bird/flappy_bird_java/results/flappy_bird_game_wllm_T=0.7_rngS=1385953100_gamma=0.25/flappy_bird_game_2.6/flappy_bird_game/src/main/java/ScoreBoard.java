/**
 * ScoreBoard class handles the scoring mechanism in the Flappy Bird game.
 * It implements pure rules for updating and managing the game score.
 */
public class ScoreBoard {
    /** Default initial score value */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Default score increment when passing a pipe */
    private static final int DEFAULT_SCORE_INCREMENT = 1;
    
    /** Current score of the game */
    private int score;
    
    /** Score increment value when bird passes a pipe */
    private int scoreIncrement;

    /**
     * Constructor initializes the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
        this.scoreIncrement = DEFAULT_SCORE_INCREMENT;
    }

    /**
     * Update the score when the bird successfully passes a pipe.
     * This method increments the score by the predefined increment value.
     */
    public void updateScore() {
        score += scoreIncrement;
    }

    /**
     * Get the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Reset the score to zero.
     * This method is useful when starting a new game.
     */
    public void resetScore() {
        score = DEFAULT_INITIAL_SCORE;
    }

    /**
     * Set the score to a specific value.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Get the score increment value.
     *
     * @return score increment
     */
    public int getScoreIncrement() {
        return scoreIncrement;
    }

    /**
     * Set the score increment value.
     *
     * @param scoreIncrement new score increment value
     */
    public void setScoreIncrement(int scoreIncrement) {
        this.scoreIncrement = scoreIncrement;
    }
}