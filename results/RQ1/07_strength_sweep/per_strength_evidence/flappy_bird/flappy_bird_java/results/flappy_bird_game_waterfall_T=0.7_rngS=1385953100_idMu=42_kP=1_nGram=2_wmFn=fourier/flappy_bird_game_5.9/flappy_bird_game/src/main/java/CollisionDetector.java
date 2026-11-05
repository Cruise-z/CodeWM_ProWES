/**
 * CollisionDetector class handles the detection of collisions between
 * the bird and pipes in the Flappy Bird game.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default gap between top and bottom pipes for collision detection */
    private static final int PIPE_GAP = 150;
    
    /** Default width of the pipes for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        
        // Check if bird's x position is within the pipe's x boundaries
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird hits the top pipe
            if (birdY < pipeTopHeight) {
                return true;
            }
            
            // Check if bird hits the bottom pipe
            if (birdY + BIRD_HEIGHT > 500 - pipeBottomHeight) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}