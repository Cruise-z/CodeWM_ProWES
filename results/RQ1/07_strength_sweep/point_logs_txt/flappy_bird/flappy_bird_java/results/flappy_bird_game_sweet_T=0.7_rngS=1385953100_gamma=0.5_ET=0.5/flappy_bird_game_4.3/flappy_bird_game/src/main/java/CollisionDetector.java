/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI dependencies.
 */
public class CollisionDetector {
    
    /** The bird object to check collisions against */
    private Bird bird;
    
    /** The pipe object to check collisions against */
    private Pipe pipe;
    
    /**
     * Constructs a new CollisionDetector with the specified bird and pipe.
     * 
     * @param bird the bird object to check collisions for
     * @param pipe the pipe object to check collisions against
     */
    public CollisionDetector(Bird bird, Pipe pipe) {
        this.bird = bird;
        this.pipe = pipe;
    }
    
    /**
     * Detects if the bird has collided with the pipe.
     * 
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision() {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x-position of the bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + Pipe.getPipeWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopPipeHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > pipeTop && 
                                   birdTop < pipeBottom;
        
        // Reset pipe bottom coordinates for bottom pipe
        pipeBottom = 600;
        double pipeTopBottom = pipeBottom - pipe.getBottomPipeHeight();
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > pipeTopBottom && 
                                      birdTop < pipeBottom;
        
        // Return true if either pipe collision occurred
        return topPipeCollision || bottomPipeCollision;
    }
}