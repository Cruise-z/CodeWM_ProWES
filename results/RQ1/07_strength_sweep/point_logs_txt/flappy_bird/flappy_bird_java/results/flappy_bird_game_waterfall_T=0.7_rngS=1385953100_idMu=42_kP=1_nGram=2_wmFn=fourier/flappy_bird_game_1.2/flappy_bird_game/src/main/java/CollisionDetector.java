/**
 * CollisionDetector class handles the detection of collisions between game elements.
 * It provides methods to check if the bird collides with pipes or ground/ceiling.
 */
public class CollisionDetector {
    
    /** The height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = SCREEN_HEIGHT - 20;
    
    /** The ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if the bird has collided with any pipes or boundaries.
     *
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position and dimensions
        double birdY = bird.getYPosition();
        double birdX = 50; // Fixed x position for bird (assumed to be constant)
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
            if (pipe == null) {
                continue;
            }
            
            double pipeX = pipe.getXPosition();
            double pipeWidth = pipe.getPipeWidth();
            double topPipeHeight = pipe.getTopPipeHeight();
            double bottomPipeHeight = pipe.getBottomPipeHeight();
            int pipeGap = pipe.getPipeGap();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
                // Check if bird is above top pipe or below bottom pipe
                if (birdY < topPipeHeight || birdY + birdHeight > topPipeHeight + pipeGap) {
                    return true;
                }
            }
        }
        
        return false;
    }
}