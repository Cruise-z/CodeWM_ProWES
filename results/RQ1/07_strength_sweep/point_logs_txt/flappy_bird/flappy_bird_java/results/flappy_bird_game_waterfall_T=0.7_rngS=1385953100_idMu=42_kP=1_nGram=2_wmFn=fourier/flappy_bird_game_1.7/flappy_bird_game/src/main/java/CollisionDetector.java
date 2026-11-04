/**
 * CollisionDetector class handles the detection of collisions between game entities.
 * It provides methods to check if the bird has collided with pipes or ground/ceiling.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final double WINDOW_HEIGHT = 400.0;
    
    /** The ground level position */
    private static final double GROUND_LEVEL = WINDOW_HEIGHT - 20.0;
    
    /** The ceiling level position */
    private static final double CEILING_LEVEL = 0.0;
    
    /**
     * Detects if the bird has collided with any pipes or boundaries.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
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
        double pipeBottomStart = pipeTopHeight + pipe.getPipeGap();
        double pipeBottomHeight = pipe.getBottomPipeHeight();
        double pipeBottomTop = pipeBottomStart;
        double pipeBottomBottom = pipeBottomTop + pipeBottomHeight;
        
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
            birdBottom > pipeBottomTop && 
            birdTop < pipeBottomBottom) {
            return true;
        }
        
        return false;
    }
}