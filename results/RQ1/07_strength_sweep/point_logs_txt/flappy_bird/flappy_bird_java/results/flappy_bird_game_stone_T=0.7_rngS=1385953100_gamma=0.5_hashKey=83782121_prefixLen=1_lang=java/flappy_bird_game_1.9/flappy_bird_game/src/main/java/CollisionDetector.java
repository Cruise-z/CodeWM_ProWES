/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Assuming bird starts at x=50
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTop = pipe.getTopPipeTopEdge();
        double pipeBottom = pipe.getBottomPipeTopEdge();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (birdRight > pipeLeft) && 
                                   (birdLeft < pipeRight) && 
                                   (birdBottom > pipeTop) && 
                                   (birdTop < pipeTop + pipe.getTopPipeHeight());
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (birdRight > pipeLeft) && 
                                      (birdLeft < pipeRight) && 
                                      (birdBottom > pipeBottom) && 
                                      (birdTop < pipeBottom + (600 - pipeBottom));
        
        return topPipeCollision || bottomPipeCollision;
    }
}