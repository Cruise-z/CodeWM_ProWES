/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 52;
    
    /** Default top pipe height minimum */
    private static final int TOP_PIPE_HEIGHT_MIN = 50;
    
    /** Default bottom pipe height minimum */
    private static final int BOTTOM_PIPE_HEIGHT_MIN = 50;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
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