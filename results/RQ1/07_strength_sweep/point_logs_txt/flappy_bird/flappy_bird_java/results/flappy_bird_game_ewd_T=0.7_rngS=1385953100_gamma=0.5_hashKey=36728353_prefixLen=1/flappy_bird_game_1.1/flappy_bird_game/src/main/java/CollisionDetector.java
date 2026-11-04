/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the pipe for collision detection */
    private static final int PIPE_HEIGHT = 300;
    
    /** Default width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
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
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        
        // Check if bird is within the horizontal range of the pipe
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            
            // Check if bird collides with top pipe
            if (birdY < topPipeY + PIPE_HEIGHT) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > bottomPipeY) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}