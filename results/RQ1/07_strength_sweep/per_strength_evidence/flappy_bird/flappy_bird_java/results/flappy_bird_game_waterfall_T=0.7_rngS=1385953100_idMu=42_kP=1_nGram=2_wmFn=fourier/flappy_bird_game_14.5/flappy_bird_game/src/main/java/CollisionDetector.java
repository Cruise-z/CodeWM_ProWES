/**
 * CollisionDetector class handles the detection of collisions between game elements.
 * It provides methods to check if the bird has collided with pipes or ground/ceiling.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int GAME_WIDTH = 400;
    
    /** Default ground level position */
    private static final int GROUND_LEVEL = GAME_HEIGHT - 20;
    
    /** Default ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if the bird has collided with any pipe, ground, or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the array of pipes to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() >= GROUND_LEVEL || bird.getYPosition() <= CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            if (pipe != null && checkPipeCollision(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the bird has collided with a specific pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object to check collision against
     * @return true if collision detected, false otherwise
     */
    private boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30; // Assume bird width is 30
        int birdHeight = 30; // Assume bird height is 30
        
        // Get pipe positions and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Define pipe hitboxes (top and bottom pipes)
        // Top pipe hitbox
        int topPipeY = 0;
        int topPipeHeightActual = topPipeHeight;
        
        // Bottom pipe hitbox
        int bottomPipeY = topPipeHeight + gapSize;
        int bottomPipeHeightActual = bottomPipeHeight;
        
        // Check if bird's bounding box intersects with either pipe hitbox
        // Top pipe collision check
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > topPipeY && 
            birdY < topPipeY + topPipeHeightActual) {
            return true;
        }
        
        // Bottom pipe collision check
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > bottomPipeY && 
            birdY < bottomPipeY + bottomPipeHeightActual) {
            return true;
        }
        
        return false;
    }
}