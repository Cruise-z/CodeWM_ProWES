/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * Implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The ground level */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level */
    private static final int CEILING_LEVEL = 0;

    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     *
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getY() + bird.getHeight() > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getY() < CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            // Check if bird is within pipe's horizontal range
            if (bird.getX() + bird.getWidth() > pipe.getX() && 
                bird.getX() < pipe.getX() + pipe.getWidth()) {
                
                // Check collision with top pipe
                if (bird.getY() < pipe.getTopPipeHeight()) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (bird.getY() + bird.getHeight() > pipe.getTopPipeHeight() + pipe.getGapSize()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}