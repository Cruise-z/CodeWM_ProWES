/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** 
     * Checks if the bird has collided with a pipe or the ground/floor.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        
        // Get pipe heights
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is within the pipe's horizontal range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        // Check if bird hits the ground
        if (birdY + birdHeight > 600) {  // Assuming game height is 600 pixels
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY < 0) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}