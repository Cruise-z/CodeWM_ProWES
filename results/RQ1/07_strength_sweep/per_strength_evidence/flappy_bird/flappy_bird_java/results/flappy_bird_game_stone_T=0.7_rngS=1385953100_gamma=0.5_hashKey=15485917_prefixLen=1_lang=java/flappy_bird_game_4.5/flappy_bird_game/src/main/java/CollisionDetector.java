/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object to check
     * @param groundLevel the y-coordinate of the ground
     * @return true if collision occurs, false otherwise
     */
    public boolean checkGroundCollision(Bird bird, double groundLevel) {
        return bird.getYPosition() + bird.getHeight() > groundLevel;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object to check
     * @param ceilingLevel the y-coordinate of the ceiling
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird, double ceilingLevel) {
        return bird.getYPosition() < ceilingLevel;
    }
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param bird the bird object to check
     * @param pipe the pipe object to check against
     * @return true if collision occurs, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird boundaries
        double birdLeft = 0; // Assuming bird is always at x=0 for simplicity
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe boundaries
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getPipeWidth();
        double pipeTopHeight = pipe.getTopPipeHeight();
        double pipeBottomY = pipe.getBottomPipeY();
        
        // Check if bird's rectangle intersects with top pipe
        boolean topPipeCollision = (birdRight > pipeLeft) && 
                                  (birdLeft < pipeRight) && 
                                  (birdBottom > 0) && 
                                  (birdTop < pipeTopHeight);
        
        // Check if bird's rectangle intersects with bottom pipe
        boolean bottomPipeCollision = (birdRight > pipeLeft) && 
                                     (birdLeft < pipeRight) && 
                                     (birdBottom > pipeBottomY) && 
                                     (birdTop < 400); // Assuming screen height is 400
        
        return topPipeCollision || bottomPipeCollision;
    }
}