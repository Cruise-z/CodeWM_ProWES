/**
 * ScoreBoard manages the scoring system in the Flappy Bird game.
 * It tracks and updates the player's score based on passed pipes.
 */
public class ScoreBoard {
    /** The current score of the player */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when a pipe is passed.
     * 
     * @param passed indicates whether a pipe was passed
     */
    public void updateScore(boolean passed) {
        if (passed) {
            score += SCORE_INCREMENT;
        }
    }

    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}