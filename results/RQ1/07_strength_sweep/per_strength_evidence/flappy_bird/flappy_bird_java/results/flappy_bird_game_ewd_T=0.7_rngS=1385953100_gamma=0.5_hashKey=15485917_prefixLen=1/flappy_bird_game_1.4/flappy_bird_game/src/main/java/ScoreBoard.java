/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment applied to the score when passing a pipe. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Creates a new ScoreBoard instance with initial score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipes the array of pipes to check for passed pipes
     * @param birdX the x-coordinate of the bird
     */
    public void updateScore(Pipe[] pipes, double birdX) {
        for (Pipe pipe : pipes) {
            // Check if bird has passed this pipe and it hasn't been counted yet
            if (!pipe.isPassedBird() && birdX > pipe.getXPosition() + Pipe.getPipeWidth()) {
                this.score += SCORE_INCREMENT;
                pipe.setPassedBird(true);
            }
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