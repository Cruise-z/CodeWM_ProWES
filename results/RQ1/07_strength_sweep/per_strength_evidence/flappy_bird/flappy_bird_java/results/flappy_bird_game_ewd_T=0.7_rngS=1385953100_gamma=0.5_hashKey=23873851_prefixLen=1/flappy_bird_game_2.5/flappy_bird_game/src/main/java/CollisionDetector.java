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
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird properties
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdRadius = bird.getRadius();
        
        // Get pipe properties
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define pipe boundaries
        int pipeLeft = pipeX;
        int pipeRight = pipeX + pipeWidth;
        int pipeTopBottom = topPipeHeight;
        int pipeBottomTop = topPipeHeight + pipe.getGap();
        
        // Check if bird is within pipe's horizontal bounds
        if (birdX + birdRadius > pipeLeft && birdX - birdRadius < pipeRight) {
            // Check if bird collides with top pipe
            if (birdY - birdRadius < pipeTopBottom) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdRadius > pipeBottomTop) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}