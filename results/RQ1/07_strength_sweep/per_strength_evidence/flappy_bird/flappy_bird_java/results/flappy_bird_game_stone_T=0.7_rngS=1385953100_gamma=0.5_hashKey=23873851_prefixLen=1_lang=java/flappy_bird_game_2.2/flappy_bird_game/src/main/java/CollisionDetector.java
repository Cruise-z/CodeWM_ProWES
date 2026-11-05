/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** 
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30; // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is within the horizontal bounds of the pipe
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
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + birdHeight >= 500) {
            return true;
        }
        
        return false;
    }
}