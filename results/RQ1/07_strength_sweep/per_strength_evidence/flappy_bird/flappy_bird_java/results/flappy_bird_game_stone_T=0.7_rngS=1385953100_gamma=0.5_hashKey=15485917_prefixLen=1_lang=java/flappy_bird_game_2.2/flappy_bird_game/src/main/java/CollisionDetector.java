/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection logic without any UI dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final double WINDOW_HEIGHT = 600.0;
    
    /** The width of the game window */
    private static final double WINDOW_WIDTH = 400.0;
    
    /** The radius of the bird (approximated as circle) */
    private static final double BIRD_RADIUS = 20.0;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipes the list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position
        double birdX = WINDOW_WIDTH / 4; // Assuming bird is always at x = WINDOW_WIDTH / 4
        double birdY = bird.getYPosition();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Skip if pipe is null
            if (pipe == null) {
                continue;
            }
            
            // Get pipe properties
            double pipeX = pipe.getXPosition();
            double topPipeHeight = pipe.getTopPipeHeight();
            double bottomPipeY = pipe.getBottomPipeYPosition();
            double pipeWidth = pipe.getPipeWidth();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + pipeWidth) {
                // Check if bird collides with top pipe
                if (birdY - BIRD_RADIUS < topPipeHeight) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (birdY + BIRD_RADIUS > bottomPipeY) {
                    return true;
                }
            }
            
            // Check if bird hits the ground
            if (birdY + BIRD_RADIUS > WINDOW_HEIGHT) {
                return true;
            }
            
            // Check if bird hits the ceiling
            if (birdY - BIRD_RADIUS < 0) {
                return true;
            }
        }
        
        return false;
    }
}