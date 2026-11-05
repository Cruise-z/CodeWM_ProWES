/**
 * CollisionDetector class handles collision detection logic for the Flappy Bird game.
 * It checks for collisions between the bird and pipes, as well as the ground and ceiling.
 */
public class CollisionDetector {
    
    /** Default ground level position */
    private static final int GROUND_LEVEL = 600;
    
    /** Default ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /** Default bird radius for collision detection */
    private static final int BIRD_RADIUS = 15;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Default pipe gap */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with ground
        if (birdY + BIRD_RADIUS > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY - BIRD_RADIUS < CEILING_LEVEL) {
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
            if (birdY + BIRD_RADIUS > 600 - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}