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
    /** Top pipe height for collision detection */
    private static final int TOP_PIPE_HEIGHT = 100;
    /** Bottom pipe height for collision detection */
    private static final int BOTTOM_PIPE_HEIGHT = 100;
    /** Gap between pipes for collision detection */
    private static final int PIPE_GAP = 150;
    /** Screen height for collision detection */
    private static final int SCREEN_HEIGHT = 600;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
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
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}