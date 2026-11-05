/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The bird object to check for collisions */
    private Bird bird;
    
    /** The pipe object to check for collisions */
    private Pipe pipe;
    
    /**
     * Creates a new collision detector with the specified bird and pipe.
     * 
     * @param bird the bird to check collisions for
     * @param pipe the pipe to check collisions against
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
        double birdLeft = 50; // Fixed x position of the bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        
        // Top pipe boundaries
        double topPipeBottom = pipe.getTopPipeHeight();
        
        // Bottom pipe boundaries
        double bottomPipeTop = pipe.getTopPipeHeight() + pipe.getGapSize();
        double bottomPipeBottom = 400; // Fixed height of the game window
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > pipeLeft && 
                                   birdLeft < pipeRight && 
                                   birdBottom > 0 && 
                                   birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > pipeLeft && 
                                      birdLeft < pipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        // Return true if either pipe collision occurs
        return topPipeCollision || bottomPipeCollision;
    }
}