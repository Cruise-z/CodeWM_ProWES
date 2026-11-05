/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default pipe width for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /** Default bird width for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default bird height for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if collision detected, false otherwise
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
        
        // Check if bird is within the horizontal range of the pipe
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY + BIRD_HEIGHT > 500 || birdY < 0) {
            return true;
        }
        
        return false;
    }
}