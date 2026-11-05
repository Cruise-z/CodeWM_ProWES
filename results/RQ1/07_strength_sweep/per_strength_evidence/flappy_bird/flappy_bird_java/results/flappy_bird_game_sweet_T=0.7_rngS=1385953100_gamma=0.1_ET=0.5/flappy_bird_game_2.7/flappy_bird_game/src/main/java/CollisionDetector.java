/**
 * Detects collisions between game entities in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** Width of the bird sprite */
    private static final int BIRD_WIDTH = 34;
    /** Height of the bird sprite */
    private static final int BIRD_HEIGHT = 24;
    /** Width of the pipe sprite */
    private static final int PIPE_WIDTH = 50;
    /** Height of the screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird the bird entity
     * @param pipe the pipe entity
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with ceiling
        if (birdY <= 0) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT >= SCREEN_HEIGHT) {
            return true;
        }
        
        // Check collision with pipe
        // Check if bird's x position is within the pipe's x range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird's y position is outside the gap
            if (birdY < topPipeHeight || birdY + BIRD_HEIGHT > SCREEN_HEIGHT - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}