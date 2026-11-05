/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Screen width for boundary checking */
    private static final int SCREEN_WIDTH = 400;
    
    /** Bird radius for collision detection */
    private static final int BIRD_RADIUS = 15;
    
    /** Pipe width for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /** Minimum gap size between pipes */
    private static final int MIN_GAP_SIZE = 150;
    
    /**
     * Detect collision between bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe properties
        int pipeX = pipe.getXPosition();
        int gapPosition = pipe.getGapPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY - BIRD_RADIUS < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_RADIUS > gapPosition + MIN_GAP_SIZE) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY - BIRD_RADIUS < 0 || birdY + BIRD_RADIUS > SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}