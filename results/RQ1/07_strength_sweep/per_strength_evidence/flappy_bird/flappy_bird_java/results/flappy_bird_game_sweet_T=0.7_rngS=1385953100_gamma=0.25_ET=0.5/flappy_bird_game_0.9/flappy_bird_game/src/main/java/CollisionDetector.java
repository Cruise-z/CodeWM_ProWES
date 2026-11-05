/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** 
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @param screenHeight the height of the game screen
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int screenHeight) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdRadius = 10; // Assuming bird is represented as a circle with radius 10
        
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        if (birdX + birdRadius > pipeX && 
            birdX - birdRadius < pipeX + pipeWidth &&
            birdY - birdRadius < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdRadius > pipeX && 
            birdX - birdRadius < pipeX + pipeWidth &&
            birdY + birdRadius > screenHeight - bottomPipeHeight) {
            return true;
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY - birdRadius < 0 || birdY + birdRadius > screenHeight) {
            return true;
        }
        
        return false;
    }
}