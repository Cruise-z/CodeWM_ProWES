/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 50;  // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = (birdRight > pipeLeft) && 
                                   (birdLeft < pipeRight) && 
                                   (birdBottom > pipeTop) && 
                                   (birdTop < pipeBottom);
        
        // Calculate bottom pipe's top y coordinate
        double bottomPipeTopY = pipe.getTopHeight() + pipe.getGap();
        double bottomPipeBottomY = bottomPipeTopY + pipe.getBottomPipeHeight();
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = (birdRight > pipeLeft) && 
                                      (birdLeft < pipeRight) && 
                                      (birdBottom > bottomPipeTopY) && 
                                      (birdTop < bottomPipeBottomY);
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Checks if the bird has collided with the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if collision with ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        // Check if bird hits the ground (y position exceeds game height)
        if (bird.getY() + bird.getHeight() >= 400) {
            return true;
        }
        
        // Check if bird flies above the screen (y position is negative)
        if (bird.getY() <= 0) {
            return true;
        }
        
        return false;
    }
}