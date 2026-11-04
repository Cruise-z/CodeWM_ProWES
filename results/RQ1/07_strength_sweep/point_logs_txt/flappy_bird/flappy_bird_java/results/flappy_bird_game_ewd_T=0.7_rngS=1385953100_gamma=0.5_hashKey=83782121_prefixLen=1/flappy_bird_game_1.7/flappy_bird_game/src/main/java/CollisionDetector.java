/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the pipe or ground.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision with
     * @param groundY the y-coordinate of the ground
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, double groundY) {
        // Check if bird hits the ground
        if (bird.getY() + bird.getHeight() > groundY) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (bird.getY() < 0) {
            return true;
        }
        
        // Check if bird hits the pipe
        return checkPipeCollision(bird, pipe);
    }
    
    /**
     * Helper method to check collision between bird and pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    private boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box coordinates
        double birdLeft = 0; // Bird is always at x=0
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopHeight();
        
        // Check collision with top pipe
        if (pipeLeft < birdRight && 
            pipeRight > birdLeft && 
            pipeTop < birdBottom && 
            pipeBottom > birdTop) {
            return true;
        }
        
        // Calculate bottom pipe's top y coordinate
        double bottomPipeTopY = pipe.getBottomPipeTopY();
        double bottomPipeBottomY = bottomPipeTopY + pipe.getBottomPipeHeight();
        
        // Check collision with bottom pipe
        if (pipeLeft < birdRight && 
            pipeRight > birdLeft && 
            bottomPipeTopY < birdBottom && 
            bottomPipeBottomY > birdTop) {
            return true;
        }
        
        return false;
    }
}