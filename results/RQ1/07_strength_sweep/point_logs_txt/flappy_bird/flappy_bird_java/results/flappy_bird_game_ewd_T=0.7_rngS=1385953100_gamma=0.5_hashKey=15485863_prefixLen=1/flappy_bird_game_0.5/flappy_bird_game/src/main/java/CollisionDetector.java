/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default gap size between pipes for collision detection */
    private static final int PIPE_GAP = 150;
    
    /** Default pipe width for collision detection */
    private static final int PIPE_WIDTH = 50;
    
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
        
        // Check if bird's x position is within pipe's x range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > 600 - bottomPipeHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY + BIRD_HEIGHT > 600 || birdY < 0) {
            return true;
        }
        
        return false;
    }
}