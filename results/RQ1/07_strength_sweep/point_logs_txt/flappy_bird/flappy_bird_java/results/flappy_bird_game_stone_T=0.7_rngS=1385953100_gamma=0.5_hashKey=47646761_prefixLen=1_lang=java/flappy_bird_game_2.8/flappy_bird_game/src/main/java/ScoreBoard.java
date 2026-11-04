/**
 * Manages the score in the Flappy Bird game.
 * Implements pure rule logic for score updates.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructs a new ScoreBoard with default initial score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe The pipe that was passed
     * @return the updated score
     */
    public int updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            pipe.setPassed();
            score++;
        }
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
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = DEFAULT_INITIAL_SCORE;
    }
}