/**
 * CollisionDetector class handles the detection of collisions between game objects.
 * It provides methods to check if the bird has collided with pipes or ground/ceiling.
 */
public class CollisionDetector {
    
    /** The height of the game window for ceiling/floor collision checks */
    private static final double GAME_WINDOW_HEIGHT = 400.0;
    
    /** The ground level for collision detection */
    private static final double GROUND_LEVEL = 380.0;
    
    /** The ceiling level for collision detection */
    private static final double CEILING_LEVEL = 20.0;
    
    /**
     * Detects if the bird has collided with any pipes or boundaries.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check against
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Check collision with ground
        if (bird.getYPosition() + bird.getHeight() > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getYPosition() < CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            if (isBirdCollidingWithPipe(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the bird is colliding with a specific pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object to check against
     * @return true if collision detected, false otherwise
     */
    private boolean isBirdCollidingWithPipe(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 0; // Bird is always at x=0
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTopHeight = pipe.getTopPipeHeight();
        double pipeBottomStartY = pipeTopHeight + 150.0; // PIPE_GAP is 150.0
        double pipeBottomHeight = pipe.getBottomPipeHeight();
        double pipeBottom = pipeBottomStartY + pipeBottomHeight;
        
        // Check if bird's bounding box intersects with top pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > 0 && 
            birdTop < pipeTopHeight) {
            return true;
        }
        
        // Check if bird's bounding box intersects with bottom pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > pipeBottomStartY && 
            birdTop < pipeBottom) {
            return true;
        }
        
        return false;
    }
}