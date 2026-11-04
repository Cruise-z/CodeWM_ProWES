/**
 * Detects collisions between the bird and pipes or ground/ceiling in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The ground level position. */
    private static final int GROUND_LEVEL = 380;
    
    /** The ceiling level position. */
    private static final int CEILING_LEVEL = 0;

    /**
     * Detects if there is a collision between the bird and any pipe or boundaries.
     * 
     * @param bird the bird object to check collision for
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
            // Check if bird is within pipe's horizontal range
            if (bird.getYPosition() < pipe.getTopPipeHeight() || 
                bird.getYPosition() + bird.getHeight() > 400 - pipe.getBottomPipeHeight()) {
                
                // Check if bird is colliding with the pipe
                if (bird.getYPosition() + bird.getHeight() > pipe.getTopPipeHeight() && 
                    bird.getYPosition() < 400 - pipe.getBottomPipeHeight()) {
                    
                    // Check if bird's x position is within the pipe's width
                    if (bird.getYPosition() + bird.getWidth() > pipe.getXPosition() && 
                        bird.getYPosition() < pipe.getXPosition() + pipe.getWidth()) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
}