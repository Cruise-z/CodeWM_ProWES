/**
 * ScoreBoard class handles scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score during gameplay.
 */
public class ScoreBoard {
    /** Default initial score value */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /** Default increment value for each passed pipe */
    private static final int DEFAULT_SCORE_INCREMENT = 1;
    
    /** Score increment value */
    private int scoreIncrement;

    /**
     * Constructor initializes the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
        this.scoreIncrement = DEFAULT_SCORE_INCREMENT;
    }

    /**
     * Update the score when the bird passes through a pipe.
     * This method increases the score by the predefined increment.
     */
    public void updateScore() {
        score += scoreIncrement;
    }

    /**
     * Get the current score of the player.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Reset the score to zero.
     * This is typically called when starting a new game.
     */
    public void resetScore() {
        score = DEFAULT_SCORE;
    }

    /**
     * Set the current score.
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
     * @param scoreIncrement new score increment
     */
    public void setScoreIncrement(int scoreIncrement) {
        this.scoreIncrement = scoreIncrement;
    }
}