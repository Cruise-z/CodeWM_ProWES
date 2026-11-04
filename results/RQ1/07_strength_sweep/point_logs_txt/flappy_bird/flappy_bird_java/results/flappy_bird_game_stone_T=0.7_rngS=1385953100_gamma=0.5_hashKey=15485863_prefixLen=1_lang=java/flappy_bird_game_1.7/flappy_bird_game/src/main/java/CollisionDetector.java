/**
 * Detects collisions between the bird and pipes or ground/ceiling.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** Default ground level position */
    private static final int GROUND_LEVEL = GAME_WINDOW_HEIGHT - 20;
    
    /** Default ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's properties
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        
        // Check collision with ceiling
        if (birdY <= CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with ground
        if (birdY >= GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        // Check if bird's x position is within the pipe's x range
        if (birdX + 20 > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird's y position is within the top pipe's height range
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird's y position is within the bottom pipe's height range
            if (birdY + 20 > GROUND_LEVEL - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}