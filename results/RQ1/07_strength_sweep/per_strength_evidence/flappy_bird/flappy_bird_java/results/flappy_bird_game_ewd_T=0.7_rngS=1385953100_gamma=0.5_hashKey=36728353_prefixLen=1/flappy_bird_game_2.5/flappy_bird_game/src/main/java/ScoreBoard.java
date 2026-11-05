/**
 * ScoreBoard class manages the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score based on successful pipe passes.
 */
public class ScoreBoard {
    
    /** The current score of the player */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Constructor to initialize the scoreboard with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird successfully passes through a pipe.
     * 
     * @return the updated score
     */
    public int updateScore() {
        score += SCORE_INCREMENT;
        return score;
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