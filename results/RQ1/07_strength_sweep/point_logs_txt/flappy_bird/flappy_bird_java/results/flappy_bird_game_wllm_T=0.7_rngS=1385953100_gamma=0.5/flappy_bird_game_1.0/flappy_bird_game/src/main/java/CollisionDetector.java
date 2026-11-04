/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Detect collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30
        int birdHeight = 30; // Assuming bird height is 30
        
        // Get pipe positions and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is outside the game boundaries
        if (birdY <= 0 || birdY + birdHeight >= GAME_HEIGHT) {
            return true;
        }
        
        // Check if bird collides with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird collides with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + birdHeight > bottomPipeY) {
            return true;
        }
        
        return false;
    }
}