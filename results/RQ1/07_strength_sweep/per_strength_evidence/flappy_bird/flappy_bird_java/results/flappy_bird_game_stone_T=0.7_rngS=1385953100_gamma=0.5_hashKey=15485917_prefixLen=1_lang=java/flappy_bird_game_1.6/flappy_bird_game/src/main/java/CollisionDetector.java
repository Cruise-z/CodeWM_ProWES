/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /** The bird object involved in collision detection. */
    private Bird bird;
    
    /** The pipe object involved in collision detection. */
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
        double birdLeft = 0; // Bird is always at x=0
        double birdRight = bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = bird.getYPosition() + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipe.getXPosition() + pipe.getWidth();
        double pipeTop = pipe.getTopPipeY();
        double pipeBottom = pipe.getTopPipeY() + pipe.getTopPipeHeight();
        double pipeBottomTop = pipe.getBottomPipeY();
        double pipeBottomBottom = pipe.getBottomPipeY() + pipe.getBottomPipeHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > pipeTop && 
                                   birdTop < pipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > pipeBottomTop && 
                                      birdTop < pipeBottomBottom;
        
        // Return true if either pipe collision occurred
        return topPipeCollision || bottomPipeCollision;
    }
}