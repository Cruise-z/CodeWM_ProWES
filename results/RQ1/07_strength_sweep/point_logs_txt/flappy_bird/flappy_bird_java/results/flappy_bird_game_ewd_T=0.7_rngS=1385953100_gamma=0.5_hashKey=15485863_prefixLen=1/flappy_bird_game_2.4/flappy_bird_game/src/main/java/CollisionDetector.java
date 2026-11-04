/**
 * Detects collisions between the bird and pipes or ground/ceiling.
 * Implements pure rule logic for game collision detection.
 */
public class CollisionDetector {
    
    /** Default height of the game area */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game area */
    private static final int GAME_WIDTH = 400;
    
    /** Default ground level position */
    private static final int GROUND_LEVEL = 380;
    
    /** Default ceiling level position */
    private static final int CEILING_LEVEL = 20;
    
    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with ground
        if (birdY >= GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY <= CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Bird's hitbox dimensions
        int birdWidth = 30;
        int birdHeight = 30;
        
        // Pipe hitbox dimensions
        int pipeWidth = 50;
        
        // Check if bird's x position is within pipe's x range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check collision with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdY + birdHeight > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        return false;
    }
}