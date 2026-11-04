/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap between pipes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detect collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        
        // Define pipe boundaries
        int pipeLeft = pipeX;
        int pipeRight = pipeX + PIPE_WIDTH;
        int pipeTop = 0;
        int pipeBottom = topPipeHeight;
        int pipeTopBottom = topPipeHeight + PIPE_GAP;
        int pipeBottomTop = pipeTopBottom + PIPE_WIDTH;
        
        // Check if bird is within pipe horizontal range
        if (birdX + BIRD_WIDTH > pipeLeft && birdX < pipeRight) {
            // Check if bird collides with top pipe
            if (birdY < pipeBottom) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > pipeTopBottom) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}