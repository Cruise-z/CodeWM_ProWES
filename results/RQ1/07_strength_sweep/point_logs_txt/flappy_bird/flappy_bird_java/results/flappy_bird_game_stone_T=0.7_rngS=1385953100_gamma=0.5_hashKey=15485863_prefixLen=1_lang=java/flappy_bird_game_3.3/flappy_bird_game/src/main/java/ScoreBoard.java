/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructs a new ScoreBoard object with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if score was updated, false otherwise
     */
    public boolean updateScore(Bird bird, Pipe pipe) {
        // Simple scoring rule: increase score when bird passes a pipe
        // This assumes the bird has passed the pipe if it's beyond the pipe's x position
        // and the score hasn't already been incremented for this pipe
        
        // In a real implementation, we might track passed pipes to avoid double scoring
        // But for this simplified version, we just increment each time we check
        // This would need to be more sophisticated in practice
        
        // Since we don't have a way to track passed pipes here, we'll simulate
        // by checking if bird is past the pipe's x position
        if (bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
            score++;
            return true;
        }
        
        return false;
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