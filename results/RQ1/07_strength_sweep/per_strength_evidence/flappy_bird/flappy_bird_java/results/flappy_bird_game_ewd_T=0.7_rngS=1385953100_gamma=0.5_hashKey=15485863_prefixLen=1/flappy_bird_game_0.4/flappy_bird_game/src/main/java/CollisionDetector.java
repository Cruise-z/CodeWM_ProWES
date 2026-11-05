/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Screen width for boundary checking */
    private static final int SCREEN_WIDTH = 400;
    
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Bird radius for collision detection */
    private static final int BIRD_RADIUS = 15;
    
    /** Pipe width for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /** Minimum gap between pipes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + PIPE_WIDTH) {
            // Check if bird hits top pipe
            if (birdY - BIRD_RADIUS < topPipeHeight) {
                return true;
            }
            
            // Check if bird hits bottom pipe
            if (birdY + BIRD_RADIUS > SCREEN_HEIGHT - bottomPipeHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY - BIRD_RADIUS < 0 || birdY + BIRD_RADIUS > SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}