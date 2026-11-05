/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /** The width of the bird in pixels. */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird in pixels. */
    private static final int BIRD_HEIGHT = 30;
    
    /** The width of the pipe in pixels. */
    private static final int PIPE_WIDTH = 50;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if the bird collides with any pipe.
     * 
     * @param bird the bird object
     * @param pipes the list of pipes to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position and dimensions
        double birdX = 0; // Bird is always at x=0 in this simplified model
        double birdY = bird.getYPosition();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            double topPipeBottomY = pipe.getTopPipeBottomY();
            double bottomPipeTopY = pipe.getBottomPipeTopY();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
                // Check if bird hits top pipe
                if (birdY < topPipeBottomY) {
                    return true;
                }
                
                // Check if bird hits bottom pipe
                if (birdY + BIRD_HEIGHT > bottomPipeTopY) {
                    return true;
                }
            }
        }
        
        // Check if bird hits ground or ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > 600) { // Assuming screen height is 600
            return true;
        }
        
        return false;
    }
}