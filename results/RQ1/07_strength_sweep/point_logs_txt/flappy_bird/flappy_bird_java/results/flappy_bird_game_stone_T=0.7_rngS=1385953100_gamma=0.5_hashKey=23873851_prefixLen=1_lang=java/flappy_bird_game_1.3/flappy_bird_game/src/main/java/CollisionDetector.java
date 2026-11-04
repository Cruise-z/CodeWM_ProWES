/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    /** Height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    /** Width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    /** Top pipe height minimum value */
    private static final int TOP_PIPE_MIN_HEIGHT = 50;
    /** Bottom pipe height minimum value */
    private static final int BOTTOM_PIPE_MIN_HEIGHT = 50;
    /** Screen height for ground collision check */
    private static final int SCREEN_HEIGHT = 500;

    /**
     * Detects if the bird has collided with any pipe or the ground.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > SCREEN_HEIGHT) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}