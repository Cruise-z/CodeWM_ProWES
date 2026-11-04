/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int POINTS_PER_PIPE = 1;
    
    /**
     * Constructs a new ScoreBoard object with default score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when a pipe is passed.
     * 
     * @param pipes list of pipes to check for passed pipes
     */
    public void updateScore(java.util.List<Pipe> pipes) {
        for (Pipe pipe : pipes) {
            // Skip if pipe is off screen or already passed
            if (pipe.isOffScreen() || pipe.isPassed()) {
                continue;
            }
            
            // Fixed x position of bird
            int birdX = 50;
            // Bird's right edge
            int birdRight = birdX + 30;
            
            // Pipe's left edge
            int pipeLeft = (int) pipe.getXPosition();
            // Pipe's right edge
            int pipeRight = pipeLeft + pipe.getWidth();
            
            // If bird passes the pipe
            if (!pipe.isPassed() && birdRight > pipeRight) {
                pipe.setPassed(true);
                score += POINTS_PER_PIPE;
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
}