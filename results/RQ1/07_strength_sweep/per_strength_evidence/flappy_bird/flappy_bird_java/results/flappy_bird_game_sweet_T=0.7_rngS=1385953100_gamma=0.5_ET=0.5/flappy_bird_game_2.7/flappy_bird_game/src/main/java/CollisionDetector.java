/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** The ground level (bottom of the screen) */
    private static final int GROUND_LEVEL = GAME_HEIGHT - 20;
    
    /** The ceiling level (top of the screen) */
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
            // Skip if pipe is off screen
            if (pipe.isOffScreen()) {
                continue;
            }
            
            // Get bird's bounding box
            int birdLeft = 50; // Fixed x position of bird
            int birdRight = birdLeft + bird.getWidth();
            int birdTop = (int) bird.getYPosition();
            int birdBottom = birdTop + bird.getHeight();
            
            // Get pipe's bounding boxes
            int pipeLeft = (int) pipe.getXPosition();
            int pipeRight = pipeLeft + pipe.getWidth();
            
            // Top pipe bounding box
            int topPipeTop = 0;
            int topPipeBottom = pipe.getTopPipeHeight();
            
            // Bottom pipe bounding box
            int bottomPipeTop = topPipeBottom + pipe.getGapSize();
            int bottomPipeBottom = GAME_HEIGHT;
            
            // Check collision with top pipe
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > topPipeTop && 
                birdTop < topPipeBottom) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > bottomPipeTop && 
                birdTop < bottomPipeBottom) {
                return true;
            }
        }
        
        return false;
    }
}