/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 52;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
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
        
        // Define pipe boundaries
        int pipeLeft = pipeX;
        int pipeRight = pipeX + PIPE_WIDTH;
        int pipeTop = 0;
        int pipeBottom = topPipeHeight;
        int pipeTopBottom = 600 - bottomPipeHeight;
        int pipeBottomTop = 600;
        
        // Check if bird's bounding box intersects with pipe's bounding boxes
        // Top pipe collision check
        if (birdX + BIRD_WIDTH > pipeLeft && 
            birdX < pipeRight && 
            birdY + BIRD_HEIGHT > pipeTop && 
            birdY < pipeBottom) {
            return true;
        }
        
        // Bottom pipe collision check
        if (birdX + BIRD_WIDTH > pipeLeft && 
            birdX < pipeRight && 
            birdY + BIRD_HEIGHT > pipeTopBottom && 
            birdY < pipeBottomTop) {
            return true;
        }
        
        return false;
    }
}