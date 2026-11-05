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
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        
        // Top pipe dimensions
        int topPipeHeight = pipe.getTopPipeHeight();
        
        // Bottom pipe dimensions
        int bottomPipeY = 400 - pipe.getBottomPipeHeight(); // Assuming screen height is 400
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird's x position is within pipe's x range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > bottomPipeY) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + birdHeight >= 400) { // Assuming screen height is 400
            return true;
        }
        
        return false;
    }
}