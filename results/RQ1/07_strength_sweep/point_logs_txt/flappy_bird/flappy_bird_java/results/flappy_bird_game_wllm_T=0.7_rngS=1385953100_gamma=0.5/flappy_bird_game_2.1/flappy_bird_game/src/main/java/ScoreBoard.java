/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It implements pure rules for updating and tracking the player's score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with default score
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the score when the bird passes a pipe
     * 
     * @param pipe The pipe that was passed
     * @return updated score
     */
    public int updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            pipe.markAsPassed();
            score++;
        }
        return score;
    }
    
    /**
     * Get the current score
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Reset the score to default value
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}