/**
 * CollisionDetector class handles all collision detection logic in the Flappy Bird game.
 * It checks for collisions between the bird and pipes, as well as the bird and ground/cieling.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = 380;
    
    /** The ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object to check collision for
     * @param pipes the list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position and dimensions
        double birdX = 0; // Bird is always at x=0 in our simplified model
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            if (pipe != null) {
                // Get pipe's position and dimensions
                double pipeX = pipe.getXPosition();
                int pipeWidth = pipe.getPipeWidth();
                
                // Check if bird is horizontally aligned with pipe
                if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
                    // Check if bird is colliding with top pipe
                    if (birdY < pipe.getTopPipeHeight()) {
                        return true;
                    }
                    
                    // Check if bird is colliding with bottom pipe
                    if (birdY + birdHeight > pipe.getBottomPipeY()) {
                        return true;
                    }
                }
            }
        }
        
        // Check collision with ground
        if (birdY + birdHeight > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < CEILING_LEVEL) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}