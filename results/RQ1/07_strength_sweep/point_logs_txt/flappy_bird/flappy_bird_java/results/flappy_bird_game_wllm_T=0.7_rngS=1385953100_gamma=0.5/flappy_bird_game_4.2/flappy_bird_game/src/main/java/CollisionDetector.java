/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** 
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object in the game
     * @param pipe The pipe object in the game
     * @param windowHeight The height of the game window
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int windowHeight) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdRadius = 10; // Assuming bird radius for collision detection
        
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is outside the window vertically
        if (birdY - birdRadius <= 0 || birdY + birdRadius >= windowHeight) {
            return true;
        }
        
        // Check if bird collides with top pipe
        if (birdX + birdRadius > pipeX && 
            birdX - birdRadius < pipeX + pipeWidth &&
            birdY - birdRadius < topPipeY) {
            return true;
        }
        
        // Check if bird collides with bottom pipe
        if (birdX + birdRadius > pipeX && 
            birdX - birdRadius < pipeX + pipeWidth &&
            birdY + birdRadius > bottomPipeY) {
            return true;
        }
        
        return false;
    }
}