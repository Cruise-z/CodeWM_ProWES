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
     * @param pipes Array of pipe objects to check for passed pipes
     * @param bird The bird object whose position is checked for scoring
     */
    public void updateScore(Pipe[] pipes, Bird bird) {
        // Iterate through all pipes to check if any have been passed
        for (Pipe pipe : pipes) {
            // Check if the bird has passed this pipe and it hasn't been counted yet
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + 50) {
                // Increment score when bird passes a pipe
                this.score++;
                // Mark pipe as passed to avoid double counting
                pipe.setPassed();
            }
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