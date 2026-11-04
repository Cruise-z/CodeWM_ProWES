/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** 
     * Detects if the bird has collided with any pipe or the ground/ceiling.
     * 
     * @param bird The bird object whose position is checked for collisions
     * @param pipe The pipe object to check for collisions
     * @param windowHeight The height of the game window
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int windowHeight) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY >= windowHeight) {
            return true;
        }
        
        // Check if bird collides with the pipe
        // Bird's hitbox boundaries
        int birdLeft = birdX;
        int birdRight = birdX + 50; // Assuming bird width is 50
        int birdTop = birdY;
        int birdBottom = birdY + 50; // Assuming bird height is 50
        
        // Top pipe hitbox boundaries
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Bottom pipe hitbox boundaries
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = windowHeight - bottomPipeHeight;
        int bottomPipeBottom = windowHeight;
        
        // Check collision with top pipe
        if (birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom) {
            return true;
        }
        
        return false;
    }
}