/**
 * Detects collisions between the bird and pipes or ground/ceiling.
 * Implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 500;
    
    /** The ground level */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level */
    private static final int CEILING_LEVEL = 0;

    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check collision with ground
        if (bird.getY() + bird.getHeight() > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getY() < CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipe
        if (isBirdCollidingWithPipe(bird, pipe)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the bird is colliding with a pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    private boolean isBirdCollidingWithPipe(Bird bird, Pipe pipe) {
        // Get bird's coordinates
        double birdX = 50; // Fixed x position for bird
        double birdY = bird.getY();
        
        // Get pipe coordinates and dimensions
        double pipeX = pipe.getX();
        double pipeWidth = pipe.getWidth();
        double topPipeHeight = pipe.getTopHeight();
        double bottomPipeHeight = pipe.getBottomHeight();
        int pipeGap = pipe.getGap();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + bird.getWidth() > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird is colliding with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird is colliding with bottom pipe
            if (birdY + bird.getHeight() > GROUND_LEVEL - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}