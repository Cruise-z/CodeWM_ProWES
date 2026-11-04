/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     * 
     * @param bird the bird object
     * @param pipes the list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's position and dimensions
        double birdY = bird.getYPosition();
        double birdX = 50; // Fixed x position for bird
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with ground
        if (birdY + birdHeight >= GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY <= CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            int pipeWidth = pipe.getWidth();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
                // Check collision with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + birdHeight > GROUND_LEVEL - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}