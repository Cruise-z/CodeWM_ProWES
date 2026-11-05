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
    private static final int GROUND_LEVEL = 600;
    
    /**
     * Detects if the bird has collided with any pipe or the ground.
     *
     * @param bird The bird object to check for collisions
     * @param pipes The list of pipes to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        double birdY = bird.getYPosition();
        
        // Check if bird hits the ground
        if (birdY + BIRD_HEIGHT >= GROUND_LEVEL) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY <= 0) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            int gapSize = pipe.getGapSize();
            
            // Check if bird is within pipe's horizontal bounds
            if (pipeX < BIRD_WIDTH && pipeX + pipe.getWidth() > 0) {
                // Check if bird collides with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (birdY + BIRD_HEIGHT > GROUND_LEVEL - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}