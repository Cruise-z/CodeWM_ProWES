/**
 * Detects collisions between the bird and pipes or ground/celling.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /** Default ground level for collision detection */
    private static final int GROUND_LEVEL = 600;
    
    /** Default ceiling level for collision detection */
    private static final int CEILING_LEVEL = 0;
    
    /** Default bird width for collision calculation */
    private static final int BIRD_WIDTH = 34;
    
    /** Default bird height for collision calculation */
    private static final int BIRD_HEIGHT = 24;
    
    /** Default pipe width for collision calculation */
    private static final int PIPE_WIDTH = 52;
    
    /**
     * Detects if there is a collision between the bird and pipes or ground/ceiling.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision with
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT >= GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY <= CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird is above top pipe or below bottom pipe
            if (birdY < topPipeHeight || birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        return false;
    }
}