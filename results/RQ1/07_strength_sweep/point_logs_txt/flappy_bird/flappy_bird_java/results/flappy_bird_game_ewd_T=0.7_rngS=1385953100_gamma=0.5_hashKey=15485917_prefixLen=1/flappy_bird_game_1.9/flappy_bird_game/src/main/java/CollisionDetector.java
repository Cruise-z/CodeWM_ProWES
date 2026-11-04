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
     * Creates a new CollisionDetector instance.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     */
    public CollisionDetector(Bird bird, Pipe pipe) {
        this.bird = bird;
        this.pipe = pipe;
    }
    
    /**
     * Detects if the bird has collided with the pipe.
     * 
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision() {
        // Get bird's bounding box
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes (top and bottom)
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipe.getXPosition() + pipe.getPipeWidth();
        double topPipeBottom = pipe.getTopPipeHeight();
        double bottomPipeTop = pipe.getBottomPipeY();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (birdRight > pipeLeft) && 
                                   (birdLeft < pipeRight) && 
                                   (birdBottom > 0) && 
                                   (birdTop < topPipeBottom);
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (birdRight > pipeLeft) && 
                                      (birdLeft < pipeRight) && 
                                      (birdBottom > bottomPipeTop) && 
                                      (birdTop < pipe.getBottomPipeHeight() + bottomPipeTop);
        
        return topPipeCollision || bottomPipeCollision;
    }
}