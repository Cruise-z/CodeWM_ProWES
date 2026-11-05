/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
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
     * Collision occurs if the bird's bounding box intersects with either
     * the top or bottom pipe's bounding box.
     * 
     * @return true if a collision occurred, false otherwise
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
        
        // Top pipe bounding box
        double topPipeTop = 0;
        double topPipeBottom = pipe.getTopPipeHeight();
        
        // Bottom pipe bounding box
        double bottomPipeTop = topPipeBottom + pipe.GAP_SIZE;
        double bottomPipeBottom = 400; // Fixed height of game window
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdLeft < pipeRight && 
                                   birdRight > pipeLeft && 
                                   birdTop < topPipeBottom && 
                                   birdBottom > topPipeTop;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdLeft < pipeRight && 
                                      birdRight > pipeLeft && 
                                      birdTop < bottomPipeBottom && 
                                      birdBottom > bottomPipeTop;
        
        return topPipeCollision || bottomPipeCollision;
    }
}