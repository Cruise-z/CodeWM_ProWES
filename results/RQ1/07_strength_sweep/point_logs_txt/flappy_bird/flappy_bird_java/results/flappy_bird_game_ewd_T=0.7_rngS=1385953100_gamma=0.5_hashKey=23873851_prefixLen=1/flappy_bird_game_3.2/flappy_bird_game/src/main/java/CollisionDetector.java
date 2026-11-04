/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default pipe width for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    /** Default gap size between pipes for collision detection */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default screen height for boundary checking */
    private static final int DEFAULT_SCREEN_HEIGHT = 400;
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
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
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with top pipe
        boolean topPipeCollision = birdX + birdWidth > pipeX && 
                                   birdX < pipeX + pipeWidth && 
                                   birdY < topPipeHeight;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdX + birdWidth > pipeX && 
                                      birdX < pipeX + pipeWidth && 
                                      birdY + birdHeight > 400 - bottomPipeHeight;
        
        // Check if bird hits the ground or ceiling
        boolean groundCollision = birdY + birdHeight > DEFAULT_SCREEN_HEIGHT;
        boolean ceilingCollision = birdY < 0;
        
        // Return true if any collision occurred
        return topPipeCollision || bottomPipeCollision || groundCollision || ceilingCollision;
    }
}