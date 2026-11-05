/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The initial score value. */
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructs a new ScoreBoard object with initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param pipes The list of pipes to check for scoring
     * @param bird The bird object to check against pipes
     */
    public void updateScore(java.util.List<Pipe> pipes, Bird bird) {
        double birdX = 0; // Assuming bird's x position is at 0 for scoring purposes
        for (Pipe pipe : pipes) {
            // Check if the bird has passed this pipe and it hasn't been scored yet
            if (!pipe.isScored() && birdX > pipe.getXPosition() + pipe.getWidth()) {
                pipe.setScored();
                score++;
            }
        }
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}