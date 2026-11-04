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
     * @param bird The bird object in the game
     * @param pipe The pipe object in the game
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        
        // Check if bird is within the horizontal range of the pipe
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            int topPipeY = pipe.getTopPipeY();
            int topPipeHeight = pipe.getTopPipeHeight();
            
            if (birdY < topPipeY + topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            int bottomPipeY = pipe.getBottomPipeY();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            if (birdY + birdHeight > bottomPipeY) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + birdHeight >= GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}