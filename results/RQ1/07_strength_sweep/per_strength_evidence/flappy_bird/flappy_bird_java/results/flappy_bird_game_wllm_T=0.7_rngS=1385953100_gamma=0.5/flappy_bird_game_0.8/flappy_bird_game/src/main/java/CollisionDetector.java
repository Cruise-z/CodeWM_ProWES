/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 800;
    
    /** Margin for collision detection */
    private static final int COLLISION_MARGIN = 5;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird coordinates
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30
        int birdHeight = 30; // Assuming bird height is 30
        
        // Get pipe coordinates
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        
        // Top pipe dimensions
        int topPipeY = pipe.getTopPipeY();
        int topPipeHeight = pipe.getTopPipeHeight();
        
        // Bottom pipe dimensions
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within the horizontal range of the pipe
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
        if (birdY <= 0 || birdY + birdHeight >= GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}