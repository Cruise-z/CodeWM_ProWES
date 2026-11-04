/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /** The bird entity involved in collision detection. */
    private Bird bird;
    
    /** The pipe entity involved in collision detection. */
    private Pipe pipe;
    
    /**
     * Creates a new CollisionDetector instance.
     * 
     * @param bird the bird entity
     * @param pipe the pipe entity
     */
    public CollisionDetector(Bird bird, Pipe pipe) {
        this.bird = bird;
        this.pipe = pipe;
    }
    
    /**
     * Detects if there is a collision between the bird and the pipe.
     * 
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision() {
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
        boolean collisionWithTopPipe = checkCollision(
            birdLeft, birdRight, birdTop, birdBottom,
            pipeLeft, pipeRight, pipeTop, pipeBottom
        );
        
        // Reset pipe bottom coordinates for bottom pipe check
        pipeTop = pipe.getBottomPipeY();
        pipeBottom = pipeTop + pipe.getBottomPipeHeight();
        
        // Check for collision with bottom pipe
        boolean collisionWithBottomPipe = checkCollision(
            birdLeft, birdRight, birdTop, birdBottom,
            pipeLeft, pipeRight, pipeTop, pipeBottom
        );
        
        return collisionWithTopPipe || collisionWithBottomPipe;
    }
    
    /**
     * Helper method to check if two rectangles intersect.
     * 
     * @param birdLeft   left edge of bird bounding box
     * @param birdRight  right edge of bird bounding box
     * @param birdTop    top edge of bird bounding box
     * @param birdBottom bottom edge of bird bounding box
     * @param pipeLeft   left edge of pipe bounding box
     * @param pipeRight  right edge of pipe bounding box
     * @param pipeTop    top edge of pipe bounding box
     * @param pipeBottom bottom edge of pipe bounding box
     * @return true if rectangles intersect, false otherwise
     */
    private boolean checkCollision(
        double birdLeft, double birdRight, double birdTop, double birdBottom,
        double pipeLeft, double pipeRight, double pipeTop, double pipeBottom) {
        
        return birdRight > pipeLeft && 
               birdLeft < pipeRight && 
               birdBottom > pipeTop && 
               birdTop < pipeBottom;
    }
}