/**
 * CollisionDetector class handles the detection of collisions between game elements.
 * It provides methods to check if the bird has collided with pipes or ground/ceiling.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int GAME_WIDTH = 400;
    
    /** Default ground level position */
    private static final int GROUND_LEVEL = GAME_HEIGHT - 20;
    
    /** Default ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if the bird has collided with any pipes or boundaries.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() >= GROUND_LEVEL || bird.getYPosition() <= CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            if (pipe != null && checkPipeCollision(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the bird has collided with a specific pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object to check against
     * @return true if collision detected, false otherwise
     */
    private boolean checkPipeCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird's x-position is within the pipe's x-range
        if (birdX + 20 > pipeX && birdX < pipeX + pipeWidth) {  // Assuming bird width is 20
            // Check if bird's y-position collides with top pipe or bottom pipe
            if (birdY < topPipeHeight || birdY + 20 > GROUND_LEVEL - bottomPipeHeight) {  // Assuming bird height is 20
                return true;
            }
        }
        
        return false;
    }
}