/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopPipeHeight();
        
        // Check for collision with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > pipeTop && 
                                   birdTop < pipeBottom;
        
        // Reset pipe bottom coordinates for bottom pipe check
        pipeBottom = WINDOW_HEIGHT;
        double pipeTopBottom = pipeBottom - pipe.getBottomPipeHeight();
        
        // Check for collision with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > pipeTopBottom && 
                                      birdTop < pipeBottom;
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Detects if the bird has collided with the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        double birdY = bird.getYPosition();
        return birdY >= GROUND_LEVEL || birdY <= CEILING_LEVEL;
    }
}