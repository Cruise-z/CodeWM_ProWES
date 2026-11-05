/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It implements pure rule logic for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** The current score of the player */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called whenever the bird successfully passes a pipe.
     */
    public void updateScore() {
        score += SCORE_INCREMENT;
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