/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any dependencies
 * on UI or environment-specific code.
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
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding box coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipe.getX() + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopHeight();
        double pipeBottomTop = pipe.getBottomPipeTopY();
        double pipeBottomBottom = pipeBottomTop + pipe.getWidth(); // Assuming pipe width equals height for bottom pipe
        
        // Check if bird collides with top pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > pipeTop && 
            birdTop < pipeBottom) {
            return true;
        }
        
        // Check if bird collides with bottom pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > pipeBottomTop && 
            birdTop < pipeBottomBottom) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the bird hits the ground or ceiling.
     *
     * @param bird the bird object
     * @param screenHeight the height of the screen
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird, double screenHeight) {
        double birdY = bird.getY();
        double birdHeight = bird.getHeight();
        
        // Check if bird hits the ground
        if (birdY + birdHeight >= screenHeight) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY <= 0) {
            return true;
        }
        
        return false;
    }
}