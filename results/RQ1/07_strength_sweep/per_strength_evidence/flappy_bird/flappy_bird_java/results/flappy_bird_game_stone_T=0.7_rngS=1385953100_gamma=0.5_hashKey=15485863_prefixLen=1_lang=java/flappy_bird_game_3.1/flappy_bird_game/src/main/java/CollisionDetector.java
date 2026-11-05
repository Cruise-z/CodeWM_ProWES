/**
 * Detects collisions between the bird and pipes or ground/ceiling.
 * Implements pure rule logic for game collision detection.
 */
public class CollisionDetector {
    
    /** Default height of the game area */
    private static final int GAME_HEIGHT = 500;
    
    /** Default width of the game area */
    private static final int GAME_WIDTH = 400;
    
    /** Default radius of the bird for collision purposes */
    private static final int BIRD_RADIUS = 15;
    
    /** Default gap size between pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with ceiling
        if (birdY - BIRD_RADIUS <= 0) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_RADIUS >= GAME_HEIGHT) {
            return true;
        }
        
        // Check collision with pipes
        // Check if bird's x position is within pipe's x range
        if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + PIPE_WIDTH) {
            // Check collision with top pipe
            if (birdY - BIRD_RADIUS < topPipeHeight) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdY + BIRD_RADIUS > GAME_HEIGHT - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}