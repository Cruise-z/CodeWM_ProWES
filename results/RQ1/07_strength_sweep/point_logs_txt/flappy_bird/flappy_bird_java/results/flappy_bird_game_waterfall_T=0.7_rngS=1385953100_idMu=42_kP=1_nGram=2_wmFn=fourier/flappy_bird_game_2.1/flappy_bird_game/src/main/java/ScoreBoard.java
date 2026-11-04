/**
 * ScoreBoard class manages the scoring system in the Flappy Bird game.
 * It implements pure rule logic for updating and tracking the player's score.
 */
public class ScoreBoard {
    
    /** Default initial score value */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the player */
    private int score;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe The pipe that was passed by the bird
     */
    public void updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            this.score++;
            pipe.markAsPassed();
        }
    }
    
    /**
     * Gets the current score of the player.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}