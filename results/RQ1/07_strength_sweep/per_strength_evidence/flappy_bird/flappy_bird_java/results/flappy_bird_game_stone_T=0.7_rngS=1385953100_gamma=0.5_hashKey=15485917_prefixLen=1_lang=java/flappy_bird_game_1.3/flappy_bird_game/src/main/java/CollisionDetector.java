/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection logic without any UI or environment dependencies.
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
        double birdLeft = 0; // Assuming bird starts at x=0
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTop = pipe.getTopPipeY();
        double pipeBottom = pipe.getTopPipeY() + pipe.getTopPipeHeight();
        
        // Check for collision with top pipe
        boolean collisionWithTopPipe = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > pipeTop && 
                                      birdTop < pipeBottom;
        
        // Update pipe's bottom pipe coordinates
        double bottomPipeTop = pipe.getBottomPipeY();
        double bottomPipeBottom = bottomPipeTop + pipe.getBottomPipeHeight();
        
        // Check for collision with bottom pipe
        boolean collisionWithBottomPipe = birdRight > pipeLeft && 
                                          birdLeft < pipeRight && 
                                          birdBottom > bottomPipeTop && 
                                          birdTop < bottomPipeBottom;
        
        // Return true if either pipe has a collision
        return collisionWithTopPipe || collisionWithBottomPipe;
    }
}