/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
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
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision() {
        // Get bird's bounding box coordinates
        double birdLeft = 0; // Bird is always at x=0
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopPipeHeight();
        double pipeBottomTop = pipe.getBottomPipeTopY();
        double pipeBottomBottom = pipeBottomTop + pipe.getPipeGap(); // Assuming gap is the height of the bottom pipe
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (birdRight > pipeLeft) && 
                                   (birdLeft < pipeRight) && 
                                   (birdBottom > pipeTop) && 
                                   (birdTop < pipeBottom);
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (birdRight > pipeLeft) && 
                                      (birdLeft < pipeRight) && 
                                      (birdBottom > pipeBottomTop) && 
                                      (birdTop < pipeBottomBottom);
        
        return topPipeCollision || bottomPipeCollision;
    }
}