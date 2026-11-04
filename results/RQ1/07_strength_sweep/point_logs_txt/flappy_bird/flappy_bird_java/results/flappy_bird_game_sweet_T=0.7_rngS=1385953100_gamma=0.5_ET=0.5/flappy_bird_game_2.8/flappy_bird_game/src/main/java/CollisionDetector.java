/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * This class implements pure collision detection rules without any dependencies on UI or environment.
 */
public class CollisionDetector {
    
    /** The height of the game screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = SCREEN_HEIGHT - 20;
    
    /** The ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if there is a collision between the bird and any pipe or ground/ceiling.
     * 
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getYPosition() + bird.getHeight() > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getYPosition() < CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            // Get pipe positions
            double pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Calculate pipe boundaries
            int pipeRight = (int) (pipeX + Pipe.getPipeWidth());
            int pipeTopBottom = topPipeHeight;
            int pipeBottomTop = topPipeHeight + Pipe.getGapSize();
            
            // Get bird boundaries
            double birdLeft = 50; // Assuming bird starts at x=50
            double birdRight = birdLeft + bird.getWidth();
            double birdTop = bird.getYPosition();
            double birdBottom = bird.getYPosition() + bird.getHeight();
            
            // Check if bird is within pipe horizontal range
            if (birdRight > pipeX && birdLeft < pipeRight) {
                // Check if bird collides with top pipe
                if (birdTop < pipeTopBottom) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (birdBottom > pipeBottomTop) {
                    return true;
                }
            }
        }
        
        return false;
    }
}