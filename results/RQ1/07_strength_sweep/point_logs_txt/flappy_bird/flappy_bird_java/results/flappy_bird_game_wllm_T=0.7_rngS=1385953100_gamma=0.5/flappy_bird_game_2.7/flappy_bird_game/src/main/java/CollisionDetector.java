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
        int pipeWidth = pipe.getWidth();
        
        // Check if bird collides with the top pipe
        if (birdX + 30 > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird collides with the bottom pipe
        if (birdX + 30 > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + 30 > windowHeight - bottomPipeHeight) {
            return true;
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY >= windowHeight - 30) {
            return true;
        }
        
        return false;
    }
}