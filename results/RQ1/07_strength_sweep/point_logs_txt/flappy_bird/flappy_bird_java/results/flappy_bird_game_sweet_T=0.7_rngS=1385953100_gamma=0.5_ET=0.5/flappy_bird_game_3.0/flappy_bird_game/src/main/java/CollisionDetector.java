/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements the core collision detection logic.
 */
public class CollisionDetector {
    
    /** The bird object to check for collisions */
    private Bird bird;
    
    /** The pipe object to check for collisions */
    private Pipe pipe;
    
    /**
     * Constructs a new CollisionDetector with the specified bird and pipe.
     * 
     * @param bird the bird object to check for collisions
     * @param pipe the pipe object to check for collisions
     */
    public CollisionDetector(Bird bird, Pipe pipe) {
        this.bird = bird;
        this.pipe = pipe;
    }
    
    /**
     * Detects if there is a collision between the bird and the pipe.
     * 
     * @return true if there is a collision, false otherwise
     */
    public boolean detectCollision() {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x-position of the bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopPipeHeight();
        
        // Check if the bird collides with the top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > pipeTop && 
                                   birdTop < pipeBottom;
        
        // Reset pipe bottom coordinates for bottom pipe
        pipeBottom = 400;
        double pipeTopBottom = pipeBottom - pipe.getBottomPipeHeight();
        
        // Check if the bird collides with the bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > pipeTopBottom && 
                                      birdTop < pipeBottom;
        
        // Return true if either pipe collision occurs
        return topPipeCollision || bottomPipeCollision;
    }
}