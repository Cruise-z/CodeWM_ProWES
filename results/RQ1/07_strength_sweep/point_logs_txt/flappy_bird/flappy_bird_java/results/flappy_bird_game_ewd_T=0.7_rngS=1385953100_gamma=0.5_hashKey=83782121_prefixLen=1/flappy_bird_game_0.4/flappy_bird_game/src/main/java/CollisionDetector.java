/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The bird object involved in collision detection */
    private Bird bird;
    
    /** The pipe object involved in collision detection */
    private Pipe pipe;
    
    /**
     * Creates a new collision detector with the specified bird and pipe.
     * 
     * @param bird the bird object to check for collisions
     * @param pipe the pipe object to check for collisions
     */
    public CollisionDetector(Bird bird, Pipe pipe) {
        this.bird = bird;
        this.pipe = pipe;
    }
    
    /**
     * Detects if the bird has collided with the pipe.
     * 
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision() {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x-position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getPipeWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopPipeHeight();
        
        // Check for collision with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > pipeTop && 
                                   birdTop < pipeBottom;
        
        // Reset pipe bottom coordinates for bottom pipe check
        pipeBottom = 400; // Assuming game height is 400
        double pipeTopBottom = pipeBottom - pipe.getBottomPipeHeight();
        
        // Check for collision with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > pipeTopBottom && 
                                      birdTop < pipeBottom;
        
        // Return true if either pipe collision occurred
        return topPipeCollision || bottomPipeCollision;
    }
}