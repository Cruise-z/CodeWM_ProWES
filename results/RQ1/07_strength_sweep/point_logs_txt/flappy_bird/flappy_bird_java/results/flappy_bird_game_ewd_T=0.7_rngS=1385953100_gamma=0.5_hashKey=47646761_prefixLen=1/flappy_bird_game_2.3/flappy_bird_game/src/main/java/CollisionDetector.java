/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection logic without side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird boundaries
        double birdLeft = 50; // Assuming bird starts at x=50
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe boundaries
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getPipeWidth();
        double pipeTopBottom = pipe.getTopPipeHeight();
        double pipeBottomTop = pipe.getBottomPipeY();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (birdRight > pipeLeft) && 
                                   (birdLeft < pipeRight) && 
                                   (birdBottom > 0) && 
                                   (birdTop < pipeTopBottom);
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (birdRight > pipeLeft) && 
                                      (birdLeft < pipeRight) && 
                                      (birdBottom > pipeBottomTop) && 
                                      (birdTop < 400); // Assuming screen height is 400
        
        return topPipeCollision || bottomPipeCollision;
    }
}