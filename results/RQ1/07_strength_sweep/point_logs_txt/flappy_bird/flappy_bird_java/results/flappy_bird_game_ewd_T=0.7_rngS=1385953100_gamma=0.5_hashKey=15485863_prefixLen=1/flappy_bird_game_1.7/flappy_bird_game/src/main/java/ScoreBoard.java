/**
 * Manages the score in the Flappy Bird game.
 * Handles score updates and tracking.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructs a new ScoreBoard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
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