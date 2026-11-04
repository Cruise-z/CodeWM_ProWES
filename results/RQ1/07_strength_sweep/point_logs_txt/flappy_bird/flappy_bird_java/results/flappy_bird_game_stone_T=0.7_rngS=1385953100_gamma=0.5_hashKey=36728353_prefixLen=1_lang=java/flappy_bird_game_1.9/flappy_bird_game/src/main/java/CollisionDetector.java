/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The width of the bird for collision detection. */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird for collision detection. */
    private static final int BIRD_HEIGHT = 30;
    
    /** The ground level for collision detection. */
    private static final int GROUND_LEVEL = 400;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     *
     * @param bird The bird object to check collision for
     * @param pipes The list of pipes to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird position
        double birdX = 100; // Fixed x position for simplicity
        double birdY = bird.getYPosition();
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe horizontal bounds
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + pipe.getWidth()) {
                // Check collision with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                // Check collision with bottom pipe
                if (birdY + BIRD_HEIGHT > GROUND_LEVEL - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}