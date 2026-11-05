/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /** Width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Top pipe height */
    private static final int PIPE_TOP_HEIGHT = 100;
    
    /** Bottom pipe height */
    private static final int PIPE_BOTTOM_HEIGHT = 100;
    
    /** Gap size between pipes */
    private static final int PIPE_GAP_SIZE = 150;
    
    /** Pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Screen height */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detect collision between bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        int pipeWidth = pipe.getPipeWidth();
        
        // Check if bird is within pipe x bounds
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + pipeWidth) {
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
        if (birdY < 0 || birdY + BIRD_HEIGHT > SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}