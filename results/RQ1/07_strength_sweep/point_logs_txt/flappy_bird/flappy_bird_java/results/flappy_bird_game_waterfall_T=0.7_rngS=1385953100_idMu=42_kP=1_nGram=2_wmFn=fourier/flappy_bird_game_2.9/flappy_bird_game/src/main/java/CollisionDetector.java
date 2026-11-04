/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the bird for collision calculation */
    private static final int BIRD_HEIGHT = 20;
    
    /** Default width of the bird for collision calculation */
    private static final int BIRD_WIDTH = 20;
    
    /** Default height of the pipe for collision calculation */
    private static final int PIPE_HEIGHT = 500;
    
    /** Default width of the pipe for collision calculation */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe positions and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeYPosition();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird's x position is within the pipe's x boundaries
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > bottomPipeY) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= PIPE_HEIGHT) {
            return true;
        }
        
        return false;
    }
}