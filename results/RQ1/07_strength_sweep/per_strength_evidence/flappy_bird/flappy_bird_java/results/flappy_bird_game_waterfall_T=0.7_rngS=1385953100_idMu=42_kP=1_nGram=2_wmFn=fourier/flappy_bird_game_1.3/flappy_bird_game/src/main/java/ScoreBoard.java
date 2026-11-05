/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It tracks and updates the player's score based on successful pipe passes.
 */
public class ScoreBoard {
    
    /** The current score of the player */
    private int score;
    
    /** The increment value for each successful pipe pass */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructor initializes the score to zero
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird successfully passes a pipe
     * 
     * @param pipes the array of pipes to check for passed pipes
     */
    public void updateScore(Pipe[] pipes) {
        // Iterate through all pipes to check if any have been passed
        for (Pipe pipe : pipes) {
            if (pipe != null && !pipe.isPassedBird()) {
                // In our simplified model, bird is always at x=0
                // So we consider a pipe passed when it moves past the bird's position
                if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                    // Mark pipe as passed and increase score
                    pipe.setPassedBird(true);
                    this.score += SCORE_INCREMENT;
                }
            }
        }
    }
    
    /**
     * Gets the current score
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}