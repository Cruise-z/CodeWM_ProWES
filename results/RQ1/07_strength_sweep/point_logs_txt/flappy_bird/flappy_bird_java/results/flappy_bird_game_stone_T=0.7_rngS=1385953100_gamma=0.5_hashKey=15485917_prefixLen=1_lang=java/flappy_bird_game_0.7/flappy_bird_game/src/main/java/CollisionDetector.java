/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The bird object to check for collisions. */
    private Bird bird;
    
    /** The pipe object to check for collisions. */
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
        double birdLeft = 50; // Fixed x position of the bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopPipeHeight();
        
        // Check for collision with top pipe
        boolean topPipeCollision = isColliding(birdLeft, birdRight, birdTop, birdBottom,
                                               pipeLeft, pipeRight, pipeTop, pipeBottom);
        
        // Update bottom pipe's top coordinate
        double bottomPipeTop = pipe.getBottomPipeTopY();
        double bottomPipeBottom = 400; // Fixed height of the game window
        
        // Check for collision with bottom pipe
        boolean bottomPipeCollision = isColliding(birdLeft, birdRight, birdTop, birdBottom,
                                                  pipeLeft, pipeRight, bottomPipeTop, bottomPipeBottom);
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Helper method to check if two rectangles are colliding.
     * 
     * @param birdLeft Left edge of the bird's bounding box
     * @param birdRight Right edge of the bird's bounding box
     * @param birdTop Top edge of the bird's bounding box
     * @param birdBottom Bottom edge of the bird's bounding box
     * @param pipeLeft Left edge of the pipe's bounding box
     * @param pipeRight Right edge of the pipe's bounding box
     * @param pipeTop Top edge of the pipe's bounding box
     * @param pipeBottom Bottom edge of the pipe's bounding box
     * @return true if rectangles are colliding, false otherwise
     */
    private boolean isColliding(double birdLeft, double birdRight, double birdTop, double birdBottom,
                                double pipeLeft, double pipeRight, double pipeTop, double pipeBottom) {
        return birdRight > pipeLeft && 
               birdLeft < pipeRight && 
               birdBottom > pipeTop && 
               birdTop < pipeBottom;
    }
}